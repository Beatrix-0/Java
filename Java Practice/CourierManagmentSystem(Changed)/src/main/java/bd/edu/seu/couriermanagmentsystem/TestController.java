package bd.edu.seu.couriermanagmentsystem;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class TestController {

    @FXML
    private TextField name;

    String s  = "";
    @FXML
    void name(ActionEvent event) {
        s = name.getText();
    }

    @FXML
    void sign(ActionEvent event) {
        System.out.println(s);
    }

}
