package bd.edu.seu.dresspay;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class newPageController {

    @FXML
    private TextField depAmount;

    @FXML
    private TextField depMobile;

    @FXML
    private TextField withAmount;

    @FXML
    private TextField withMobile;

    @FXML
    void doDeposit(ActionEvent event) {
        try{
            Connection connection = connectionSingleton.getConnection();
            Statement statement = connection.createStatement();
            String query = "INSERT INTO transiction VALUES ('"+ depMobile.getText() +"','"+ "Deposit" +"','"+ depAmount.getText() +"');";
            statement.executeUpdate(query);
            System.out.println("Deposited Successfully");
        } catch (SQLException EX){
            EX.printStackTrace();
        }
    }

    @FXML
    void doWithdraw(ActionEvent event) {
        try{
//            Connection connetion = DriverManager.getConnection("jdbc:mysql://localhost:3306/payment", "root", "12344321");
            Connection connection = connectionSingleton.getConnection();
            Statement statement = connection.createStatement();
            String query = "INSERT INTO transiction VALUES ('"+ withMobile.getText() +"','"+ "Withdraw" +"','"+ withAmount.getText() +"');";
            statement.executeUpdate(query);
            System.out.println("Withdraw Successfully");
        } catch (SQLException EX){
            EX.printStackTrace();
        }
    }

    @FXML
    void goBack(ActionEvent event) {
        HelloApplication.changeScene("page");
    }

}
