package bd.edu.seu.couriermanagmentsystem.Employee.EmployeeDeshboard.Features;

import bd.edu.seu.couriermanagmentsystem.User.Model.Courier;
import bd.edu.seu.couriermanagmentsystem.User.UserService.userService;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.input.MouseEvent;

import javax.swing.plaf.IconUIResource;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

import static bd.edu.seu.couriermanagmentsystem.Employee.EmployeeLoginAndRegister.EmployeeLoginController.zone;

public class empoloyeeLogController implements Initializable {

    @FXML
    private TableColumn<Courier, Number> coNo;

    @FXML
    private TableColumn<Courier, Number> coNo1;

    @FXML
    private TableColumn<Courier, String> colAdress;

    @FXML
    private TableColumn<Courier, String> colAdress1;

    @FXML
    private TableColumn<Courier, String> colName;

    @FXML
    private TableColumn<Courier, String> colName1;

    @FXML
    private TableColumn<Courier, String> colStatus;

    @FXML
    private TableColumn<Courier, String> colStatus1;

    @FXML
    private TableColumn<Courier, Number> colTrack;

    @FXML
    private TableColumn<Courier, Number> colTrack1;

    @FXML
    private TableColumn<Courier, Number> colWeight;

    @FXML
    private TableColumn<Courier, Number> colWeight1;

    @FXML
    private TableView<Courier> pickupDataTable;

    @FXML
    private TableView<Courier> pickupDataTable1;

    ObservableList<Courier> courierData = FXCollections.observableArrayList();
    ObservableList<Courier> courierData1 = FXCollections.observableArrayList();
    userService userService = new userService();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        // System.out.println(zone);
        coNo.setCellValueFactory(c -> new SimpleIntegerProperty(pickupDataTable.getItems().indexOf(c.getValue()) + 1));
        colTrack.setCellValueFactory(c-> new SimpleIntegerProperty(c.getValue().getTracking()));
        colName.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getReceiverName()));
        colAdress.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getReceiverAdsress()));
        colWeight.setCellValueFactory(c-> new SimpleIntegerProperty(c.getValue().getWeight()));
        colStatus.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getStatus()));
        try {
            List<Courier> allCouriers = userService.getCourierList();
            List<Courier> filteredCouriers = allCouriers.stream().filter(c -> c.getCheck() == 2 && c.getPickupZone().equals(zone)).collect(Collectors.toList());
            courierData.clear();
            courierData.addAll(filteredCouriers);
            pickupDataTable.setItems(courierData);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error in employeePickupController");
        }


        coNo1.setCellValueFactory(c -> new SimpleIntegerProperty(pickupDataTable1.getItems().indexOf(c.getValue()) + 1));
        colTrack1.setCellValueFactory(c-> new SimpleIntegerProperty(c.getValue().getTracking()));
        colName1.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getReceiverName()));
        colAdress1.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getReceiverAdsress()));
        colWeight1.setCellValueFactory(c-> new SimpleIntegerProperty(c.getValue().getWeight()));
        colStatus1.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getStatus()));
        try {
            List<Courier> allCouriers1 = userService.getCourierList();
            List<Courier> filteredCouriers1 = allCouriers1.stream().filter(c -> c.getCheck() >= 3   && c.getPickupZone().equals(zone)).collect(Collectors.toList());
            courierData1.clear();
            courierData1.addAll(filteredCouriers1);
            pickupDataTable1.setItems(courierData1);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error in employeePickupController");
        }
    }
}
