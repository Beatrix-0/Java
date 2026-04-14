package bd.edu.seu.couriermanagmentsystem.User.loginAndRegister;

import bd.edu.seu.couriermanagmentsystem.HelloApplication;
import bd.edu.seu.couriermanagmentsystem.User.Model.User;
import bd.edu.seu.couriermanagmentsystem.User.UserService.userService;
import bd.edu.seu.couriermanagmentsystem.utill.connectionSingleton;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.sql.Connection;
import java.sql.Statement;
import java.time.LocalDate;

public class userRegisterController {

    @FXML
    private TextArea userAddress;

    @FXML
    private DatePicker userBirthday;

    @FXML
    private TextField userEmail;

    @FXML
    private TextField userName;

    @FXML
    private TextField userNumber;

    @FXML
    private PasswordField userPassword;

    String U_Address = "", U_Birthday = "" , U_Email = "" , U_Name = "" , U_Number = "" , U_Password = "";
    Alert alert = new Alert(Alert.AlertType.ERROR);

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

    // Based on BD number
    boolean isValidNumber(String number) {
        if (number == null || number.length() != 11) return false;
        if (number.charAt(0) != '0' || number.charAt(1) == '0') return false;
        return true;
    }

    @FXML
    void backHome(ActionEvent event) {
        HelloApplication.changeScene("userLoginPage");
    }


    userService userService = new userService();

    @FXML
    void userRegister(ActionEvent event) {
        // Check if all the form fill up or not
        // if filled up then insert int databases( Admin -> userDetails)
        U_Address = userAddress.getText();
        LocalDate myDate = userBirthday.getValue();
        if (myDate != null) {
            U_Birthday = myDate.toString();
        }
        U_Email = userEmail.getText();
        U_Name = userName.getText();
        U_Number = userNumber.getText();
        U_Password = userPassword.getText();

        if ( U_Name.length() == 0 ){
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Enter Name");
            alert.showAndWait();
        }
        else if (!isValidGmail(U_Email)){
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Enter Valid Email");
            alert.showAndWait();
        }
        else if ( myDate == null|| myDate.isAfter(LocalDate.now())){
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Enter Valid Birthday");
            alert.showAndWait();
        }
        else if ( !isValidNumber(U_Number)){
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Enter Valid Number");
            alert.showAndWait();
        }
        else if(U_Address.length() == 0){
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Enter Address");
            alert.showAndWait();
        }
        else if (U_Password.length() == 0){
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Enter Password");
            alert.showAndWait();
        }
        else if ( U_Address.length() == 0 || U_Birthday.length() == 0 || U_Email.length() == 0 || U_Name.length() == 0 || U_Number.length() == 0 || U_Password.length() == 0){
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("All information is required");
            alert.showAndWait();
        }
        else {
                User user = new User ( U_Name , U_Email , U_Number , U_Address , U_Birthday , U_Password);
                userService.insert(user);
                alert.setTitle("Complete");
                alert.setHeaderText(null);
                alert.setContentText("Registration Complete");
                alert.showAndWait();
                System.out.println("User Registered Successfully");
                HelloApplication.changeScene("userLoginPage");

        }
    }

}
