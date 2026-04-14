package bd.edu.seu.couriermanagmentsystem.User.loginAndRegister;

import bd.edu.seu.couriermanagmentsystem.HelloApplication;
import bd.edu.seu.couriermanagmentsystem.utill.connectionSingleton;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ResourceBundle;

public class userLoginController implements Initializable {

    @FXML
    private TextField customerEmail;

    @FXML
    private TextField customerPassword;

    @FXML
    private ComboBox<String> loginOption;

    public static String Umail , Uname;

    Alert alert = new Alert(Alert.AlertType.ERROR);
    @FXML
    void customerLogin(ActionEvent event) {
        Umail = customerEmail.getText();
        String email = customerEmail.getText();
        String password = customerPassword.getText();
        try{
            Connection connection = connectionSingleton.getConnection();
            Statement statement = connection.createStatement();
            String query = "SELECT * FROM userdetails ";
            ResultSet resultSet = statement.executeQuery(query);
            boolean ok = false;
            while (resultSet.next()) {
                String tmpEmail = resultSet.getString("userEmail");
                String tmpPassword = resultSet.getString("userPassword");
                if ( tmpEmail.equals(email) && tmpPassword.equals(password)) {
                    Uname = resultSet.getString("userName");
                    ok = true;
                    break;
                }
            }
            if (ok){
                HelloApplication.changeScene("userDeshBoard");
            }
            else {
                alert.setTitle("Error");
                alert.setHeaderText(null);
                alert.setContentText("Wrong Email or Password");
                alert.showAndWait();
            }
        } catch (Exception ex ){
            ex.printStackTrace();
            System.out.println("userLoginController");
        }
       // HelloApplication.changeScene("userDeshBoard");

    }

    @FXML
    void customerRegister(MouseEvent event) {
        HelloApplication.changeScene("userRegisterPage");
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

}
