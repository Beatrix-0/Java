package bd.edu.seu.practiceproject.Controller;

import bd.edu.seu.practiceproject.HelloApplication;
import bd.edu.seu.practiceproject.Utill.connectionSingleton;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class LoginPageController {

    @FXML
    private PasswordField loginPassword;

    @FXML
    private TextField loginUsername;

    @FXML
    private PasswordField registerPassword;

    @FXML
    private TextField registerUsername;

    @FXML
    void login(ActionEvent event) {
        String username = loginUsername.getText();
        String pass = loginPassword.getText();
        try{
            Connection connection = connectionSingleton.getConnection();
            Statement statement = connection.createStatement();
            String query = "SELECT * FROM login";
            ResultSet resultSet = statement.executeQuery(query);

            boolean ok = false;
            while( resultSet.next()){
                String luser = resultSet.getString("username");
                String lpass= resultSet.getString("password");
                if ( luser.equals(username) && lpass.equals(pass)){
                    ok = true;
                    break ;
                }
            }

            if (ok){
                HelloApplication.changeScene("homePage");
            }
            else {
                System.out.println("Incorrect Password ");
            }
        }catch (Exception ex ){
            ex.printStackTrace();
        }


    }

    @FXML
    void register(ActionEvent event) {
        String username = registerUsername.getText();
        String pass = registerPassword.getText();

        try{
            Connection connection = connectionSingleton.getConnection();
            Statement statement = connection.createStatement();
            String query = "INSERT INTO login VALUES( '"+username+ "' , '" + pass + "' )";
            statement.executeUpdate(query);
            System.out.println("Registration done");
        }catch (Exception ex ){
            ex.printStackTrace();
        }
    }

}
