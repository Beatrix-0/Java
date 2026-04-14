package bd.edu.seu.ct1;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class Test2Controller implements Initializable {
    @FXML
    public TextField Name ;
    @FXML
    public void goToTest1(){
        HelloApplication.changeScene("Test");
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Name.setText(HelloApplication.name);
    }
}
