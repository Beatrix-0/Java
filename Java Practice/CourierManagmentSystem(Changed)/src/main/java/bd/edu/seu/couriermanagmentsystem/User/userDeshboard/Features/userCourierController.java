package bd.edu.seu.couriermanagmentsystem.User.userDeshboard.Features;

import bd.edu.seu.couriermanagmentsystem.HelloApplication;
import bd.edu.seu.couriermanagmentsystem.User.Model.Courier;
import bd.edu.seu.couriermanagmentsystem.User.UserService.userService;
import bd.edu.seu.couriermanagmentsystem.User.loginAndRegister.userLoginController;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;

import java.net.URL;
import java.time.LocalDate;
import java.util.Random;
import java.util.ResourceBundle;

public class userCourierController implements Initializable {

    @FXML
    private TextArea Adress;

    @FXML
    private TextField Name;

    @FXML
    private TextField Number;

    @FXML
    private ComboBox<String> SelectZone;

    @FXML
    private Slider weight;

    @FXML
    private Label amount;

    int x ;
    @FXML
    void weightMove(MouseEvent event) {
        x = (int)weight.getValue();
        amount.setText(String.valueOf((int)weight.getValue()));

    }

    int trackingNo (){
        Random rand = new Random();
        int min = 1_000_000;
        int max = 9_999_999;

        int number = min + rand.nextInt(max - min + 1);
        number = Math.abs(number);
        return number;
    }
    userService userService = new userService();
    Alert alert = new Alert(Alert.AlertType.INFORMATION);
    public static String track1 , nameR1 , numberR1 , zoneR1 , adressR1 , weightR1 , dateR1 , priceR1;
    @FXML
    void Submit(ActionEvent event) {
        String nameR= Name.getText();
        String numberR= Number.getText();
        String zoneR= SelectZone.getSelectionModel().getSelectedItem();
        String adressR= Adress.getText();
        int weightR= x ;
        int track = trackingNo();
        Courier courier = new Courier( track , nameR , numberR , zoneR , adressR , weightR , "Booked" , 1 , userLoginController.mail);
        LocalDate today = LocalDate.now();
        String date = today.toString();
        track1 = String.valueOf(track);
        nameR1 = nameR;
        numberR1 = numberR;
        zoneR1 = zoneR;
        adressR1 = adressR;
        weightR1 = String.valueOf(weightR);
        dateR1 = date;
        priceR1 = "0.0" ;
        userService.insertCourier(courier);
        alert.setTitle("Success");
        alert.setHeaderText(null);
        alert.setContentText("Successfully Added Courier");
        alert.showAndWait();
        HelloApplication.changeScene("userInvoice");
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        ObservableList<String> zoneList = FXCollections.observableArrayList();
        zoneList.add("Uttara");
        zoneList.add("Mirpur");
        zoneList.add("Tejgaon");
        zoneList.add("Jatrabari");
        SelectZone.setItems(zoneList);
    }
}
