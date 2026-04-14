package bd.edu.seu.couriermanagmentsystem.Admin.AdminDeshboard.Features;

import bd.edu.seu.couriermanagmentsystem.User.Model.User;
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

public class adminUserDetailsController implements Initializable {

    @FXML
    private TableColumn<User, String> colAddress;

    @FXML
    private TableColumn<User, String> colBirthday;

    @FXML
    private TableColumn<User, String> colEmail;

    @FXML
    private TableColumn<User, String> colName;

    @FXML
    private TableColumn<User, Number> colNo;

    @FXML
    private TableColumn<User, String> colPhone;

    @FXML
    private TableView<User> userTableData;

    userService userService = new userService();
    ObservableList<User> userData = FXCollections.observableArrayList();
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colNo.setCellValueFactory(c->new SimpleIntegerProperty(userTableData.getItems().indexOf(c.getValue())+1));
        colName.setCellValueFactory(c->new SimpleStringProperty(c.getValue().getUserName()));
        colEmail.setCellValueFactory(c->new SimpleStringProperty(c.getValue().getUserEmail()));
        colPhone.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getUserNumber()));
        colAddress.setCellValueFactory(c->new SimpleStringProperty(c.getValue().getUserAddress()));
        colBirthday.setCellValueFactory(c->new SimpleStringProperty(c.getValue().getUserBirthday()));

        try{
            userData.addAll(userService.getUserList());
            userTableData.setItems(userData);
        }catch (Exception e){
            e.printStackTrace();
            System.out.println("Problem in adminUserDetailsController");
        }
    }
}
