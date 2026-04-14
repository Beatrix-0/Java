package bd.edu.seu.couriermanagmentsystem.User.userDeshboard.Features;

import bd.edu.seu.couriermanagmentsystem.HelloApplication;
import bd.edu.seu.couriermanagmentsystem.User.Model.User;
import bd.edu.seu.couriermanagmentsystem.User.UserService.userService;
import bd.edu.seu.couriermanagmentsystem.User.loginAndRegister.userLoginController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class userUpdateController {

    @FXML
    private TextArea adress;

    @FXML
    private DatePicker birthday;

    @FXML
    private TextField mobile;

    @FXML
    private TextField userName;

    userService userService = new userService();

    Alert alert = new Alert(Alert.AlertType.CONFIRMATION);

    @FXML
    void update(ActionEvent event) {
        String userAdress = adress.getText();
        String userBithday = birthday.getValue().toString();
        String userMobile = mobile.getText();
        String username = userName.getText();

        User user = new User ( username , userLoginController.Umail , userMobile , userAdress , userBithday);
        //userService.update( user , userLoginController.mail );
        userService.update(user);
        alert.setTitle("Success");
        alert.setHeaderText(null);
        alert.setContentText("Success");
        alert.showAndWait();
        HelloApplication.changeScene("userDeshboard");
    }

}
