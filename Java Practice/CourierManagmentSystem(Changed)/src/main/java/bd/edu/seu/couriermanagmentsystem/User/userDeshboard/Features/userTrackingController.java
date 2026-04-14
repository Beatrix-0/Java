package bd.edu.seu.couriermanagmentsystem.User.userDeshboard.Features;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class userTrackingController implements Initializable {

    @FXML
    private Button trackNumberB;

    @FXML
    private Label trackNumberl;

    @FXML
    private TextField trackNumbertextf;
    @FXML
    private Label trackDetails;

    @FXML
    void TrackButton(ActionEvent event) {
        trackNumberl.setVisible(false);
        trackNumbertextf.setVisible(false);
        trackNumberB.setVisible(false);

        // Database e tracking number pele details show korbe
        trackDetails.setVisible(true);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        trackDetails.setVisible(false); // Tracking details ready thabe Database theke
    }
}
