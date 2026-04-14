package bd.edu.seu.couriermanagmentsystem.Employee.EmployeeDeshboard.Features;

import bd.edu.seu.couriermanagmentsystem.Employee.EmployeeLoginAndRegister.EmployeeLoginController;
import bd.edu.seu.couriermanagmentsystem.HelloApplication;
import bd.edu.seu.couriermanagmentsystem.User.Model.Courier;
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
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.input.MouseEvent;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

import static bd.edu.seu.couriermanagmentsystem.Employee.EmployeeLoginAndRegister.EmployeeLoginController.zone;

public class employeePickupController implements Initializable {

    @FXML
    private Button cancle;

    @FXML
    private Button pickup;

    @FXML
    private TableColumn<Courier, Number> coNo;

    @FXML
    private TableColumn<Courier, String> colAction;

    @FXML
    private TableColumn<Courier, String> colAdress;

    @FXML
    private TableColumn<Courier, String> colName;

    @FXML
    private TableColumn<Courier, String> colStatus;

    @FXML
    private TableColumn<Courier, Number> colTrack;

    @FXML
    private TableColumn<Courier, Number> colWeight;


    @FXML
    private TableView<Courier> pickupDataTable;
    Alert alert = new Alert(Alert.AlertType.INFORMATION);

    @FXML
    void Cancle(ActionEvent event) {
        try{
            Connection connection = connectionSingleton.getConnection();
            String query = "UPDATE courierdata SET status = ? , chk = ? WHERE tracking = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, "Pickup Cancalled");
            preparedStatement.setInt(2, 0 );
            preparedStatement.setInt(3, track);
            preparedStatement.executeUpdate();
            alert.setTitle("Cancelled");
            alert.setHeaderText(null);
            alert.setContentText("Pickup Cancelled");
            alert.showAndWait();
            HelloApplication.changeScene("employeeDeshboardPage");

        }catch (Exception e){
            e.printStackTrace();
            System.out.println("Error in employeePickupController");
        }
    }

    @FXML
    void Pickup(ActionEvent event) {
        try{
            Connection connection = connectionSingleton.getConnection();
            String query = "UPDATE courierdata SET status = ? , chk = ? WHERE tracking = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, "Pickup Done");
            preparedStatement.setInt(2, 2 );
            preparedStatement.setInt(3, track);
            preparedStatement.executeUpdate();
            alert.setTitle("Success");
            alert.setHeaderText(null);
            alert.setContentText("Pickup Done");
            alert.showAndWait();
            HelloApplication.changeScene("employeeDeshboardPage");
        }catch (Exception e){
            e.printStackTrace();
            System.out.println("Error in employeePickupController");
        }
    }

    int track;
    @FXML
    void modify(MouseEvent event) {
        Courier courier = pickupDataTable.getSelectionModel().getSelectedItem();
        if (courier != null) {
            track = courier.getTracking();
            pickup.setVisible(true);
            cancle.setVisible(true);
        }
    }

    userService userService = new userService();
    ObservableList<Courier> courierData = FXCollections.observableArrayList();
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
       // System.out.println(zone);
        coNo.setCellValueFactory(c -> new SimpleIntegerProperty(pickupDataTable.getItems().indexOf(c.getValue()) + 1));
        colAction.setCellValueFactory(c-> new SimpleStringProperty("Click"));
        colTrack.setCellValueFactory(c-> new SimpleIntegerProperty(c.getValue().getTracking()));
        colName.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getReceiverName()));
        colAdress.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getReceiverAdsress()));
        colWeight.setCellValueFactory(c-> new SimpleIntegerProperty(c.getValue().getWeight()));
        colStatus.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getStatus()));

        try {
            List<Courier> allCouriers = userService.getCourierList();
            List<Courier> filteredCouriers = allCouriers.stream().filter(c -> c.getStatus().equals("Booked") && c.getCheck() == 1 && c.getPickupZone().equals(zone)).collect(Collectors.toList());
            courierData.clear();
            courierData.addAll(filteredCouriers);
            pickupDataTable.setItems(courierData);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error in employeePickupController");
        }
    }
}
