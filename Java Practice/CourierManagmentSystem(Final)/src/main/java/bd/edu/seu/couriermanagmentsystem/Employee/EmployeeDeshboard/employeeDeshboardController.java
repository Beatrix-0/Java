package bd.edu.seu.couriermanagmentsystem.Employee.EmployeeDeshboard;

import bd.edu.seu.couriermanagmentsystem.Employee.EmployeeLoginAndRegister.EmployeeLoginController;
import bd.edu.seu.couriermanagmentsystem.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class employeeDeshboardController implements Initializable {

    @FXML
    private Label text;
    @FXML
    private Label textZone;

    @FXML
    private AnchorPane sceneShower;

    private AnchorPane employeeDeliveryPagePane;
    private AnchorPane employeeHomePagePane;
    private AnchorPane employeeLogPagePane;
    private AnchorPane employeePickupPagePane;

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
    void Deliveries(ActionEvent event) {
        employeeDeliveryPagePane = loadPageOnce("employeeDeliveryPage", employeeDeliveryPagePane);
        setScenePane(employeeDeliveryPagePane);
    }

    @FXML
    void Home(ActionEvent event) {
        employeeHomePagePane = loadPageOnce("employeeHomePage", employeeHomePagePane);
        setScenePane(employeeHomePagePane);
    }

    @FXML
    void Logout(ActionEvent event) {
        HelloApplication.changeScene("employeeLoginPage");
    }

    @FXML
    void Logs(ActionEvent event) {
        employeeLogPagePane = loadPageOnce("employeeLogPage", employeeLogPagePane);
        setScenePane(employeeLogPagePane);
    }

    @FXML
    void Pickups(ActionEvent event) {
        employeePickupPagePane = loadPageOnce("employeePickupPage", employeePickupPagePane);
        setScenePane(employeePickupPagePane);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        employeeHomePagePane = loadPageOnce("employeeHomePage", employeeHomePagePane);
        setScenePane(employeeHomePagePane);
        text.setText(EmployeeLoginController.name);
        textZone.setText(EmployeeLoginController.zone);
    }
}
