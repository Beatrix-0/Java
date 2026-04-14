package bd.edu.seu.couriermanagmentsystem.User.userDeshboard;

import bd.edu.seu.couriermanagmentsystem.HelloApplication;
import bd.edu.seu.couriermanagmentsystem.utill.connectionSingleton;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ResourceBundle;

import static bd.edu.seu.couriermanagmentsystem.User.loginAndRegister.userLoginController.Uname;

public class userDeshboardController implements Initializable {

    @FXML
    private AnchorPane sceneShower;

    @FXML
    private Label usernameLabel;

    // Cache panes for each page
    private AnchorPane userCourierPagePane;
    private AnchorPane userHomePagePane;
    private AnchorPane userStatusPagePane;
    private AnchorPane userTrackingPagePane;
    private AnchorPane userUpdatePagePane;

    private AnchorPane loadPageOnce(String fxml, AnchorPane cachedPane) {
        if (cachedPane == null) {
            try {
                cachedPane = FXMLLoader.load(getClass().getResource("/bd/edu/seu/couriermanagmentsystem/" + fxml + ".fxml"));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return cachedPane;
    }

    private void setScenePane(AnchorPane pane) {
        if (pane != null) {
            sceneShower.getChildren().setAll(pane);
        }
    }

    @FXML
    void userCourier(ActionEvent event) {
        userCourierPagePane = loadPageOnce("userCourierPage", userCourierPagePane);
        setScenePane(userCourierPagePane);
    }

    @FXML
    void userHome(ActionEvent event) {
        userHomePagePane = loadPageOnce("userHomePage", userHomePagePane);
        setScenePane(userHomePagePane);
    }

    @FXML
    void userLogout(ActionEvent event) {
        HelloApplication.changeScene("userLoginPage");
    }

    @FXML
    void userStatus(ActionEvent event) {
        userStatusPagePane = loadPageOnce("userStatusPage", userStatusPagePane);
        setScenePane(userStatusPagePane);
    }

    @FXML
    void userTracking(ActionEvent event) {
        userTrackingPagePane = loadPageOnce("userTrackingPage", userTrackingPagePane);
        setScenePane(userTrackingPagePane);
    }

    @FXML
    void userUpdate(ActionEvent event) {
        userUpdatePagePane = loadPageOnce("userUpdatePage", userUpdatePagePane);
        setScenePane(userUpdatePagePane);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        userHomePagePane = loadPageOnce("userHomePage", userHomePagePane);
        setScenePane(userHomePagePane);
        usernameLabel.setText(Uname);
    }
}
