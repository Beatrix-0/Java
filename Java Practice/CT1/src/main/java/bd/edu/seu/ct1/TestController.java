package bd.edu.seu.ct1;

import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class TestController {
    @FXML
    public TextField username;
    @FXML
    public PasswordField password;
    @FXML
    public void goToRegister() {
       // System.out.println(username.getText() + " " + password.getText());
        HelloApplication.changeScene("Test2");
    }
}
