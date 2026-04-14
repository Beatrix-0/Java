package bd.edu.seu.couriermanagmentsystem.Admin.AdminDeshboard;

import bd.edu.seu.couriermanagmentsystem.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class adminDeshboardController implements Initializable {

    @FXML
    private AnchorPane sceneShower;

    // Cache panes and controllers here:
    private AnchorPane adminHomePagePane;
    private AnchorPane adminStaffApprovePagePane;
    private AnchorPane adminStaffDetailsPagePane;
    private AnchorPane adminStatusPagePane;
    private AnchorPane userTrackingPagePane;
    private AnchorPane adminUserDetailsPagePane;
    private AnchorPane adminPaymentpane;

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
    void adminHome(ActionEvent event) {
        adminHomePagePane = loadPageOnce("adminHomePage", adminHomePagePane);
        setScenePane(adminHomePagePane);
    }

    @FXML
    void adminPayment(ActionEvent event) {
        adminPaymentpane = loadPageOnce("adminMoneyTransaction", adminPaymentpane);
        setScenePane(adminPaymentpane);
    }

    @FXML
    void adminLogout(ActionEvent event) {
        HelloApplication.changeScene("adminLoginPage");
    }

    @FXML
    void adminSApprove(ActionEvent event) {
        adminStaffApprovePagePane = loadPageOnce("adminStaffApprovePage", adminStaffApprovePagePane);
        setScenePane(adminStaffApprovePagePane);
    }

    @FXML
    void adminSdetails(ActionEvent event) {
        adminStaffDetailsPagePane = loadPageOnce("adminStaffDetailsPage", adminStaffDetailsPagePane);
        setScenePane(adminStaffDetailsPagePane);
    }

    @FXML
    void adminStatus(ActionEvent event) {
        adminStatusPagePane = loadPageOnce("adminStatusPage", adminStatusPagePane);
        setScenePane(adminStatusPagePane);
    }

    @FXML
    void adminTracking(ActionEvent event) {
        userTrackingPagePane = loadPageOnce("userTrackingPage", userTrackingPagePane);
        setScenePane(userTrackingPagePane);
    }

    @FXML
    void adminUdetails(ActionEvent event) {
        adminUserDetailsPagePane = loadPageOnce("adminUserDetailsPage", adminUserDetailsPagePane);
        setScenePane(adminUserDetailsPagePane);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        adminHomePagePane = loadPageOnce("adminHomePage", adminHomePagePane);
        setScenePane(adminHomePagePane);
    }
}

