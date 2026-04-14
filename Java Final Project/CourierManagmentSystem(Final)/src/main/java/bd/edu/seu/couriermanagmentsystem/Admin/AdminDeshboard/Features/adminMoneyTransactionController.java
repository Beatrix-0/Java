package bd.edu.seu.couriermanagmentsystem.Admin.AdminDeshboard.Features;

import bd.edu.seu.couriermanagmentsystem.HelloApplication;
import bd.edu.seu.couriermanagmentsystem.User.Model.Courier;
import bd.edu.seu.couriermanagmentsystem.User.Model.Transaction;
import bd.edu.seu.couriermanagmentsystem.User.UserService.userService;
import bd.edu.seu.couriermanagmentsystem.utill.connectionSingleton;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.input.MouseEvent;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

public class adminMoneyTransactionController implements Initializable {

    @FXML
    private TableColumn<Courier, Number> coNo;

    @FXML
    private TableColumn<Courier, Number> coNo1;

    @FXML
    private TableColumn<Courier, String> colCollect;

    @FXML
    private TableColumn<Courier, String> colCollect1;

    @FXML
    private TableColumn<Courier, String> colStatus;

    @FXML
    private TableColumn<Courier, String> colStatus1;

    @FXML
    private TableColumn<Courier, Number> colTrack;

    @FXML
    private TableColumn<Courier, Number> colTrack1;

    @FXML
    private TableView<Courier> pickupDataTable;

    @FXML
    private TableView<Courier> pickupDataTable1;

    Alert alert = new Alert(Alert.AlertType.INFORMATION);

    int track ;
    @FXML
    void modify(MouseEvent event) {
        Courier courier = pickupDataTable.getSelectionModel().getSelectedItem();
        if( courier != null ) {
            track = courier.getTracking();
        }
    }

    @FXML
    void approve(ActionEvent event) {
        try{
            Connection connection = connectionSingleton.getConnection();

            // Admin Wallet
            String query = "SELECT price , upkg FROM updateprice WHERE name = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, "match" );
            ResultSet resultSet = preparedStatement.executeQuery();
            if( resultSet.next() ) {
                prevBalance = resultSet.getDouble("price");
                balanceKg = resultSet.getDouble("upkg");
            }

            List<Courier> couriers = userService.getCourierList();
            int totalWeight = couriers.stream().filter(c -> c.getCheck() == 3 && c.getTracking() == track).mapToInt(Courier::getWeight).sum();
            double newBalance = prevBalance + balanceKg*totalWeight;

            String query1 = "UPDATE updateprice SET price = ? WHERE name = ?";
            PreparedStatement preparedStatement1 = connection.prepareStatement(query1);
            preparedStatement1.setDouble(1, newBalance);
            preparedStatement1.setString(2, "match" );
            preparedStatement1.executeUpdate();

            // User Wallet
            LocalDate today = LocalDate.now();
            String date = today.toString();
            for (Courier it : couriers) {
                if (it.getCheck() == 3 && it.getTracking() == track) {
                    String amount = it.getCollectAmount();
                    String type = "Courier Payment";
                    String email = it.getReceiverEmail();
                    String check = "1";
                    Transaction transaction = new Transaction(date , amount , type , email , check );
                    userService.insertTransiction(transaction);
                    break;
                }
            }

            // Update ( 3 -> 4 )
            String query2 = "UPDATE courierdata SET chk = ? WHERE chk = ? AND tracking = ?";
            PreparedStatement preparedStatement2 = connection.prepareStatement(query2);
            preparedStatement2.setInt(1, 4 );
            preparedStatement2.setInt(2, 3);
            preparedStatement2.setInt(3, track);
            preparedStatement2.executeUpdate();
            alert.setHeaderText(null);
            alert.setContentText("Payment Done");
            alert.showAndWait();
            HelloApplication.changeScene("adminDeshboardPage");

        }catch (Exception e){
            e.printStackTrace();
            System.out.println("Error in employeePickupController");
        }
    }

    double prevBalance , balanceKg;
    @FXML
    void approveAll(ActionEvent event) {
        try{
            Connection connection = connectionSingleton.getConnection();

            // Admin Wallet
            String query = "SELECT price , upkg FROM updateprice WHERE name = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, "match" );
            ResultSet resultSet = preparedStatement.executeQuery();
            if( resultSet.next() ) {
                prevBalance = resultSet.getDouble("price");
                balanceKg = resultSet.getDouble("upkg");
            }

            List<Courier> couriers = userService.getCourierList();
            int totalWeight = couriers.stream().filter(c -> c.getCheck() == 3).mapToInt(Courier::getWeight).sum();
            double newBalance = prevBalance + balanceKg*totalWeight;
           // System.out.println(prevBalance + " " + balanceKg + " " + totalWeight);

            String query1 = "UPDATE updateprice SET price = ? WHERE name = ?";
            PreparedStatement preparedStatement1 = connection.prepareStatement(query1);
            preparedStatement1.setDouble(1, newBalance);
            preparedStatement1.setString(2, "match" );
            preparedStatement1.executeUpdate();


            // User Wallet
            LocalDate today = LocalDate.now();
            String date = today.toString();
            for (Courier it : couriers) {
                if (it.getCheck() == 3) {
                    String amount = it.getCollectAmount();
                    String type = "Courier Payment";
                    String email = it.getReceiverEmail();
                    String check = "1";
                    Transaction transaction = new Transaction(date , amount , type , email , check );
                    userService.insertTransiction(transaction);
                }
            }

            // Update ( 3 -> 4 )
            String query2 = "UPDATE courierdata SET chk = ? WHERE chk = ?";
            PreparedStatement preparedStatement2 = connection.prepareStatement(query2);
            preparedStatement2.setInt(1, 4 );
            preparedStatement2.setInt(2, 3);
            preparedStatement2.executeUpdate();
            alert.setHeaderText(null);
            alert.setContentText("Payment Done");
            alert.showAndWait();
            HelloApplication.changeScene("adminDeshboardPage");
        }catch (Exception e){
            e.printStackTrace();
            System.out.println("Error in employeePickupController");
        }
    }

    userService userService = new userService();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        coNo.setCellValueFactory(c -> new SimpleIntegerProperty(pickupDataTable.getItems().indexOf(c.getValue()) + 1));
        colTrack.setCellValueFactory(c-> new SimpleIntegerProperty(c.getValue().getTracking()));
        colCollect.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getCollectAmount()));
        colStatus.setCellValueFactory(c -> new SimpleStringProperty("Payment Processing"));

        coNo1.setCellValueFactory(c -> new SimpleIntegerProperty(pickupDataTable1.getItems().indexOf(c.getValue()) + 1));
        colTrack1.setCellValueFactory(c-> new SimpleIntegerProperty(c.getValue().getTracking()));
        colCollect1.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getCollectAmount()));
        colStatus1.setCellValueFactory(c -> new SimpleStringProperty("Payment Complete"));


        ObservableList<Courier> payment = FXCollections.observableArrayList();
        ObservableList<Courier> payment1 = FXCollections.observableArrayList();
        try {
            List<Courier> tmp = userService.getCourierList();
            List<Courier> fileterList = tmp.stream().filter(c -> c.getCheck() == 3).collect(Collectors.toList());
            List<Courier> fileterList1 = tmp.stream().filter(c -> c.getCheck() >= 4).collect(Collectors.toList());
            payment.addAll(fileterList);
            pickupDataTable.setItems(payment);
            payment1.addAll(fileterList1);
            pickupDataTable1.setItems(payment1);
        } catch (Exception ex) {
            ex.printStackTrace();
            System.out.println("adminMoneyTransactionController");
        }
    }
}
