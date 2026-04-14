package bd.edu.seu.couriermanagmentsystem.Employee.EmployeeLoginAndRegister;

import bd.edu.seu.couriermanagmentsystem.HelloApplication;
import bd.edu.seu.couriermanagmentsystem.utill.connectionSingleton;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

import java.net.ConnectException;
import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ResourceBundle;

public class EmployeeLoginController implements Initializable {

    @FXML
    private TextField employeEmail;

    @FXML
    private PasswordField employePassword;

    @FXML
    private ComboBox<String> loginOption;

    public static String zone;
    public static String name;
    @FXML
    void employeeLogin(ActionEvent event) {
        String mail = employeEmail.getText();
        String password = employePassword.getText();
        //System.out.println(mail + " " + password);
        try{
            Connection connection = connectionSingleton.getConnection();
            String query = "SELECT * FROM employeinfo";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                String tmpZone = resultSet.getString("empZone");
                String email = resultSet.getString("empEmail");
                if ( email.equals(employeEmail.getText())){
                    zone = tmpZone;
                    name = resultSet.getString("empName");
                    break;
                }
            }
        }catch (Exception e){
            e.printStackTrace();
            System.out.println("Problem in EmployeeLoginController");
        }
        System.out.println(zone);
        HelloApplication.changeScene("employeeDeshboardPage");
    }

    @FXML
    void employeeRegister(MouseEvent event) {
        HelloApplication.changeScene("employeeRegisterPage");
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
