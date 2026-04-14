package bd.edu.seu.classtest;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;

import java.net.URL;
import java.util.ResourceBundle;

public class Scene2Controller implements Initializable {

    @FXML
    private Label bookGenre;

    @FXML
    private Label bookName;

    @FXML
    private Label bookStatus;

    @FXML
    void back(ActionEvent event) {
        HelloApplication.changeScene("Scene1");
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        bookGenre.setText(Scene1Controller.X_genre);
        bookName.setText(Scene1Controller.X_book);
        bookStatus.setText(Scene1Controller.x_status);
    }
}
