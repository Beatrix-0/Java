package bd.edu.seu.couriermanagmentsystem.Admin.AdminloginAndRegister;

import bd.edu.seu.couriermanagmentsystem.HelloApplication;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

import java.net.URL;
import java.util.ResourceBundle;

public class adminLoginController implements Initializable {

    @FXML
    private TextField adminName;

    @FXML
    private TextField adminPassword;

    @FXML
    private ComboBox<String> loginOption;

    @FXML
    void adminLogin(ActionEvent event) {
        HelloApplication.changeScene("adminDeshboardPage");
    }

    @FXML
    void adminRegister(MouseEvent event) {

    }

    @FXML
    void selectIndividual(ActionEvent event) {
        String option = loginOption.getValue();
        if (option.equals("User")) {
            option = "userLoginPage";
        }
        else if (option.equals("Admin")) {
            option = "adminLoginPage";
        }
        else {
            option = "employeeLoginPage";
        }
        HelloApplication.changeScene(option);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        ObservableList<String> optionsIndividual = FXCollections.observableArrayList();
        optionsIndividual.add("User");
        optionsIndividual.add("Admin");
        optionsIndividual.add("Employee");
        loginOption.setItems(optionsIndividual);
    }

    public void customerLogin(ActionEvent actionEvent) {

    }

    public void customerRegister(MouseEvent mouseEvent) {

    }
}
