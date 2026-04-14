package bd.edu.seu.couriermanagmentsystem.Employee.EmployeeLoginAndRegister;

import bd.edu.seu.couriermanagmentsystem.Employee.Model.Employe;
import bd.edu.seu.couriermanagmentsystem.Employee.Service.employeService;
import bd.edu.seu.couriermanagmentsystem.HelloApplication;
import bd.edu.seu.couriermanagmentsystem.utill.connectionSingleton;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.stage.FileChooser;

import java.io.File;
import java.net.URL;
import java.sql.Connection;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class EmployeeRegsterController implements Initializable {

    Alert alert = new Alert(Alert.AlertType.INFORMATION);
    String E_Address = "" , E_Birthday = "" , E_Email = "" , E_Name = "" , E_Number = "" , E_Password = "" , E_WorkZone ="";

    @FXML
    private TextArea employeeAddress;

    @FXML
    private DatePicker employeeBirthday;

    @FXML
    private TextField employeeEmail;

    @FXML
    private TextField employeeName;

    @FXML
    private TextField employeeNumber;

    @FXML
    private PasswordField employeePassword;

    @FXML
    private ComboBox<String> employeeWorkZone;

    boolean isValidGmail(String email) {
        if (email == null) return false;
        if (!email.endsWith("@gmail.com")) return false;

        String username = email.substring(0, email.indexOf("@"));
        if (username.length() < 4 || username.length() > 30) return false;
        if (!username.matches("^[a-zA-Z0-9.]+$")) return false;
        if (username.startsWith(".") || username.endsWith(".")) return false;
        if (username.contains("..")) return false;
        return true;
    }

    boolean isValidNumber(String number) {
        if (number == null || number.length() != 11) return false;
        if (number.charAt(0) != '0' || number.charAt(1) == '0') return false;
        return true;
    }

    employeService employeService = new employeService();

    @FXML
    void registerButton(ActionEvent event) {
        E_Name = employeeName.getText();
        E_Number = employeeNumber.getText();
        E_Password = employeePassword.getText();
        if ( employeeWorkZone.getSelectionModel().getSelectedItem() != null ){
            E_WorkZone = employeeWorkZone.getSelectionModel().getSelectedItem();
        }
        E_Address = employeeAddress.getText();
        E_Email = employeeEmail.getText();
        LocalDate myDate = employeeBirthday.getValue();
        if(myDate != null ){
            E_Birthday = myDate.toString();
        }
        if( E_Name.length() == 0 ){
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Enter your name");
            alert.showAndWait();
        }
        else if( myDate == null || myDate.isAfter(LocalDate.now())){
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Enter Valid Birthday");
            alert.showAndWait();
        }
        else if( !isValidGmail(E_Email) ){
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Enter Valid Email");
            alert.showAndWait();
        }
        else if(!isValidNumber(E_Number) ){
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Enter Valid Number");
            alert.showAndWait();
        }
        else if(employeeWorkZone.getSelectionModel().getSelectedItem() == null ){
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Enter Work Zone");
            alert.showAndWait();
        }
        else if(E_Address.length() == 0 ){
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Enter Address");
            alert.showAndWait();
        }
        else if (E_Password.length() == 0 ) {
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Enter Password");
            alert.showAndWait();
        }
        else {
            Employe employe = new Employe ( E_Name , E_Birthday , E_Email , E_Number , E_WorkZone , E_Address , E_Password , "Processing" , 1) ;
            employeService.insert(employe) ;
            alert.setTitle("Success");
            alert.setHeaderText(null);
            alert.setContentText("Success");
            alert.showAndWait();
            System.out.println("REGISTER SUCCESS");
            HelloApplication.changeScene("employeeDeshboardPage");
        }
    }

    @FXML
    void back(ActionEvent event) {
        HelloApplication.changeScene("employeeDeshboardPage");
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        ObservableList<String> ZoneOptions = FXCollections.observableArrayList();
        ZoneOptions.add("Uttara");
        ZoneOptions.add("Mohakhali");
        ZoneOptions.add("Tejgaon");
        ZoneOptions.add("Jatrabari");
        employeeWorkZone.setItems(ZoneOptions);
    }
}
