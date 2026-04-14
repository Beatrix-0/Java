package bd.edu.seu.couriermanagmentsystem.User.userDeshboard.Features;

import bd.edu.seu.couriermanagmentsystem.utill.connectionSingleton;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ResourceBundle;

import static bd.edu.seu.couriermanagmentsystem.User.loginAndRegister.userLoginController.Umail;

public class userTrackingController implements Initializable {

    @FXML
    private Button trackNumberB;

    @FXML
    private Label trackNumberl;

    @FXML
    private TextField trackNumbertextf;

    @FXML
    private Label text1;

    @FXML
    private Label text2;

    @FXML
    private Label text3;

    @FXML
    private Label text4;

    @FXML
    private Label text5;

    @FXML
    private Label text6;

    @FXML
    private Label text7;

    @FXML
    private Label text8;

    @FXML
    private Label const1;

    @FXML
    private Label const2;

    @FXML
    private Label const3;

    @FXML
    private Label const4;

    @FXML
    private Label const5;

    @FXML
    private Label const6;

    @FXML
    private Label const7;

    @FXML
    private Label const8;

    @FXML
    private Label const9;

    @FXML
    void TrackButton(ActionEvent event) {

        String track = trackNumbertextf.getText();
        boolean ok = false;
        try{
            Connection connection = connectionSingleton.getConnection();
            String query = "SELECT * FROM courierdata";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                String tmpTrack = resultSet.getString("tracking");
                String tmpEmail = resultSet.getString("receiverEmail");
                if (tmpTrack.equals(track) && tmpEmail.equals(Umail)) {
                    ok = true;
                    text1.setText(track);
                    text2.setText(resultSet.getString("receiverName"));
                    text3.setText(resultSet.getString("receiverNumber"));
                    text4.setText(resultSet.getString("pickupZone"));
                    text5.setText(resultSet.getString("receiverAddress"));
                    text6.setText(resultSet.getString("weight")); // int to string
                    text7.setText(resultSet.getString("status"));
                    text8.setText(resultSet.getString("receiveAmount"));
                    break;
                }
            }
        }catch (Exception e){
            e.printStackTrace();
            System.out.println("Problem in userTrackingController");
        }

        if (ok){
            const1.setVisible(true);
            const2.setVisible(true);
            const3.setVisible(true);
            const4.setVisible(true);
            const5.setVisible(true);
            const6.setVisible(true);
            const7.setVisible(true);
            const8.setVisible(true);
            const9.setVisible(true);
            text1.setVisible(true);
            text2.setVisible(true);
            text3.setVisible(true);
            text4.setVisible(true);
            text5.setVisible(true);
            text6.setVisible(true);
            text7.setVisible(true);
            text8.setVisible(true);
        }
        else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Parcel is not found!");
            alert.showAndWait();
        }
    }

    @FXML
    void Back(ActionEvent event) {

    }
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        const1.setVisible(false);
        const2.setVisible(false);
        const3.setVisible(false);
        const4.setVisible(false);
        const5.setVisible(false);
        const6.setVisible(false);
        const7.setVisible(false);
        const8.setVisible(false);
        const9.setVisible(false);
        text1.setVisible(false);
        text2.setVisible(false);
        text3.setVisible(false);
        text4.setVisible(false);
        text5.setVisible(false);
        text6.setVisible(false);
        text7.setVisible(false);
        text8.setVisible(false);
    }
}
