package bd.edu.seu.couriermanagmentsystem.User.userDeshboard.Features;

import bd.edu.seu.couriermanagmentsystem.User.Model.Courier;
import bd.edu.seu.couriermanagmentsystem.User.Model.User;
import bd.edu.seu.couriermanagmentsystem.User.UserService.userService;
import bd.edu.seu.couriermanagmentsystem.User.loginAndRegister.userLoginController;
import bd.edu.seu.couriermanagmentsystem.utill.connectionSingleton;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

public class userStatusController implements Initializable {

    @FXML
    private TableColumn<Courier, String> colAddress;

    @FXML
    private TableColumn<Courier, String > colName;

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

    ObservableList<Courier> courierData = FXCollections.observableArrayList();
    userService userService = new userService();

    String Mail = userLoginController.Umail;
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colNo.setCellValueFactory(c -> new SimpleIntegerProperty(courierDataTable.getItems().indexOf(c.getValue()) + 1));
        colTrack.setCellValueFactory(c-> new SimpleIntegerProperty(c.getValue().getTracking()));
        colName.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getReceiverName()));
        colNumber.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getReceiverNumber()));
        colZone.setCellValueFactory(c->new SimpleStringProperty(c.getValue().getPickupZone()));
        colAddress.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getReceiverAdsress()));
        colWeight.setCellValueFactory(c-> new SimpleIntegerProperty(c.getValue().getWeight()));
        colStatus.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getStatus()));

        try{
            List<Courier> tmp = userService.getCourierList();
            List<Courier> userList = tmp.stream().filter( c-> c.getReceiverEmail().equals(Mail)).collect(Collectors.toList());
            courierData.clear();
            courierData.addAll(userList);
            courierDataTable.setItems(courierData);
        }catch (Exception e){
            e.printStackTrace();
            System.out.println("Problem in userStatusController");
        }
        courierDataTable.setItems(courierData);

    }
}
