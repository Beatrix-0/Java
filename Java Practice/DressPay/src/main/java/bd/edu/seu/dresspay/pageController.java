package bd.edu.seu.dresspay;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

import java.sql.*;

public class pageController {

    @FXML
    private TextField loginPhone;

    @FXML
    private TextField loginPin;

    @FXML
    private TextField registerName;

    @FXML
    private TextField registerPhone;

    @FXML
    private TextField registerPin;

    @FXML
    void doLogin(ActionEvent event) {
        try{
            //Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/payment", "root", "12344321");
            Connection connection = connectionSingleton.getConnection();
            Statement statement = connection.createStatement();
            String givenPhone = loginPhone.getText();
            String givenPin = loginPin.getText();
            String query = "SELECT * FROM register";
            ResultSet resultSet = statement.executeQuery(query);

            boolean ok = false;
            while (resultSet.next()){
                String phone = resultSet.getString("mobile");
                String pin = resultSet.getString("pin");

                if ( givenPhone.equals(phone) && givenPin.equals(pin)){
                    System.out.println("Login Successful");
                    ok = true;
                    break;
                }
            }
            if (!ok){
                System.out.println("Login Failed");
            }

        }catch(SQLException ex ){
            ex.printStackTrace();
        }
        HelloApplication.changeScene("newPage");

    }

    @FXML
    void doRegistration(ActionEvent event) {
        try{
//            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/payment", "root", "12344321");
            Connection connection = connectionSingleton.getConnection();
            Statement statement = connection.createStatement();
            String query = "INSERT INTO register VALUES ('"+ registerName.getText() +"','"+ registerPhone.getText() +"','"+ registerPin.getText() +"');";
            statement.executeUpdate(query);
            System.out.println("Registration Successful");
        }catch(SQLException ex ){
            ex.printStackTrace();
        }
    }

}
