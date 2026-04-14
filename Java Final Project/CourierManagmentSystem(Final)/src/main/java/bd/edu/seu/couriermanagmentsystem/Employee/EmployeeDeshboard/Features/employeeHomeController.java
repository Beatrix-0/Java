package bd.edu.seu.couriermanagmentsystem.Employee.EmployeeDeshboard.Features;

import bd.edu.seu.couriermanagmentsystem.User.Model.Courier;
import bd.edu.seu.couriermanagmentsystem.User.UserService.userService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;

import java.net.URL;
import java.sql.Connection;
import java.util.ResourceBundle;

import static bd.edu.seu.couriermanagmentsystem.Employee.EmployeeLoginAndRegister.EmployeeLoginController.zone;

public class employeeHomeController implements Initializable {

    @FXML
    private Label text1;

    @FXML
    private Label text2;

    @FXML
    private Label text3;

    userService userService = new userService();
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        ObservableList<Courier> tmp = FXCollections.observableArrayList();
        try{
            tmp.addAll(userService.getCourierList());
        }catch(Exception e){
            e.printStackTrace();
            System.out.println("Problem in employeeHomeController");
        }
        text1.setText(String.valueOf(tmp.stream().filter(c -> c.getPickupZone() != null && zone != null && c.getPickupZone().trim().equalsIgnoreCase(zone.trim()) && c.getCheck() == 1).count()));

        text2.setText(String.valueOf(tmp.stream().filter(c -> c.getPickupZone() != null && zone != null && c.getPickupZone().trim().equalsIgnoreCase(zone.trim()) && c.getCheck() == 2).count()));

        text3.setText(String.valueOf(tmp.stream().filter(c -> c.getPickupZone() != null && zone != null && c.getPickupZone().trim().equalsIgnoreCase(zone.trim()) && c.getCheck() >= 3).count()));

    }
}
