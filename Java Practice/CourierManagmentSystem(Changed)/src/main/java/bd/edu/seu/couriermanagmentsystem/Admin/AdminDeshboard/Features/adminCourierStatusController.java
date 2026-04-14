package bd.edu.seu.couriermanagmentsystem.Admin.AdminDeshboard.Features;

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

import java.net.URL;
import java.util.ResourceBundle;

public class adminCourierStatusController implements Initializable {

    @FXML
    private TableColumn<Courier, String> colAddress;

    @FXML
    private TableColumn<Courier, String> colName;

    @FXML
    private TableColumn<Courier, Number> colNo;

    @FXML
    private TableColumn<Courier, String> colNumber;

    @FXML
    private TableColumn<Courier, String> colStatus;

    @FXML
    private TableColumn<Courier, Number> colTrack;

    @FXML
    private TableColumn<Courier, Number> colWeight;

    @FXML
    private TableColumn<Courier, String> colZone;

    @FXML
    private TableView<Courier> courierDataTable;

    userService userService = new userService();
    ObservableList<Courier> courierData = FXCollections.observableArrayList();
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colNo.setCellValueFactory(c -> new SimpleIntegerProperty(courierDataTable.getItems().indexOf(c.getValue())+1));
        colTrack.setCellValueFactory(c-> new SimpleIntegerProperty(c.getValue().getTracking()));
        colName.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getReceiverName()));
        colNumber.setCellValueFactory(c->new SimpleStringProperty(c.getValue().getReceiverNumber()));
        colZone.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getPickupZone()));
        colAddress.setCellValueFactory(c->new SimpleStringProperty(c.getValue().getReceiverAdsress()));
        colWeight.setCellValueFactory(c->new SimpleIntegerProperty(c.getValue().getWeight()));
        colStatus.setCellValueFactory(c->new SimpleStringProperty(c.getValue().getStatus()));
        courierDataTable.setItems(courierData);
        
        try{
            courierData.addAll(userService.getCourierList());
            courierDataTable.setItems(courierData);
            
        }catch(Exception e){
            e.printStackTrace();
            System.out.println("Problem in adminCourierStatusController");
        }
    }
}
