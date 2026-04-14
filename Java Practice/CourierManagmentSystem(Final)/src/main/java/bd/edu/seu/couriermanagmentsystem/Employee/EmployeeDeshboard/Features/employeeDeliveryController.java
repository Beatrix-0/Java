package bd.edu.seu.couriermanagmentsystem.Employee.EmployeeDeshboard.Features;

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

public class employeeDeliveryController implements Initializable {

    @FXML
    private Button cancle;

    @FXML
    private Button deliver;

    @FXML
    private TableColumn<Courier, Number> coNo1;

    @FXML
    private TableColumn<Courier, String> colAction1;

    @FXML
    private TableColumn<Courier, String> colAdress1;

    @FXML
    private TableColumn<Courier, String> colName1;

    @FXML
    private TableColumn<Courier, String> colStatus1;

    @FXML
    private TableColumn<Courier, Number> colTrack1;

    @FXML
    private TableColumn<Courier, Number> colWeight1;


    @FXML
    private TableView<Courier> pickupDataTable1;

    Alert alert = new Alert(Alert.AlertType.INFORMATION);

    @FXML
    void Cancle(ActionEvent event) {
        try{
            Connection connection = connectionSingleton.getConnection();
            String query = "UPDATE courierdata SET status = ? , chk = ? WHERE tracking = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, "Deliver Cacalled");
            preparedStatement.setInt(2, -1 );
            preparedStatement.setInt(3, track);
            preparedStatement.executeUpdate();
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Delivery Canceled");
            alert.showAndWait();
            HelloApplication.changeScene("employeeDeshboardPage");

        }catch (Exception e){
            e.printStackTrace();
            System.out.println("Error in employeePickupController");
        }
    }

    @FXML
    void deliver(ActionEvent event) {
        try{
            Connection connection = connectionSingleton.getConnection();
            String query = "UPDATE courierdata SET status = ? , chk = ? WHERE tracking = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, "Deliver Done");
            preparedStatement.setInt(2, 3 );
            preparedStatement.setInt(3, track);
            preparedStatement.executeUpdate();
            alert.setTitle("Success");
            alert.setHeaderText(null);
            alert.setContentText("Deliver Done");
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
        Courier courier = pickupDataTable1.getSelectionModel().getSelectedItem();
        if (courier != null) {
            track = courier.getTracking();
            deliver.setVisible(true);
            cancle.setVisible(true);
        }
    }

    userService userService = new userService();
    ObservableList<Courier> courierData = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        cancle.setVisible(false);
        deliver.setVisible(false);
        // Set up cell value factories
        coNo1.setCellValueFactory(c -> new SimpleIntegerProperty(pickupDataTable1.getItems().indexOf(c.getValue()) + 1));
        colAction1.setCellValueFactory(c-> new SimpleStringProperty("Click"));
        colTrack1.setCellValueFactory(c-> new SimpleIntegerProperty(c.getValue().getTracking()));
        colName1.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getReceiverName()));
        colAdress1.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getReceiverAdsress()));
        colWeight1.setCellValueFactory(c-> new SimpleIntegerProperty(c.getValue().getWeight()));
        colStatus1.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getStatus()));

        try {
            List<Courier> allCouriers = userService.getCourierList();
            List<Courier> filteredCouriers = allCouriers.stream().filter(c -> c.getCheck() == 2&& c.getPickupZone().equals(zone)).collect(Collectors.toList());
            courierData.clear();
            courierData.addAll(filteredCouriers);
            pickupDataTable1.setItems(courierData);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error in employeePickupController");
        }
    }
}
