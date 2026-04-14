package bd.edu.seu.couriermanagmentsystem.User.userDeshboard.Features;

import bd.edu.seu.couriermanagmentsystem.HelloApplication;
import bd.edu.seu.couriermanagmentsystem.User.Model.Courier;
import bd.edu.seu.couriermanagmentsystem.User.Model.Transaction;
import bd.edu.seu.couriermanagmentsystem.User.UserService.userService;
import bd.edu.seu.couriermanagmentsystem.User.loginAndRegister.userLoginController;
import bd.edu.seu.couriermanagmentsystem.utill.connectionSingleton;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.List;
import java.util.Random;
import java.util.ResourceBundle;

import static bd.edu.seu.couriermanagmentsystem.User.loginAndRegister.userLoginController.Umail;
import static com.itextpdf.kernel.pdf.PdfName.List;

public class userCourierController implements Initializable {

    @FXML
    private TextArea Adress;

    @FXML
    private TextField Name;

    @FXML
    private TextField Number;

    @FXML
    private TextField checkNumber;

    @FXML
    private ComboBox<String> SelectZone;

    @FXML
    private Slider weight;

    @FXML
    private Label amount;

    @FXML
    private TextField description;

    @FXML
    private TextField money;

    @FXML
    private Label successRate;

    @FXML
    private Label percentSign;

    @FXML
    void AcceptanceCheck(ActionEvent event) {
        String number = checkNumber.getText();
        List<Courier> tmp = userService.getCourierList();

        long total = tmp.stream()
                .filter(c -> (c.getCheck() >= 3 || c.getCheck() == -1) && c.getReceiverNumber().equals(number))
                .count();

        long in = tmp.stream()
                .filter(c -> c.getCheck() >= 3 && c.getReceiverNumber().equals(number))
                .count();

        long out = tmp.stream()
                .filter(c -> c.getCheck() == -1 && c.getReceiverNumber().equals(number))
                .count();

        //System.out.println(number);

        // Avoid division by zero
        int percentage = (total == 0) ? 100 : (int) Math.round((double) in / total * 100);

        successRate.setText(String.valueOf(percentage));
        successRate.setVisible(true);
        percentSign.setVisible(true);

        if (percentage <= 50) {
            successRate.setStyle("-fx-text-fill: red;");
        } else if (percentage <= 75) {
            successRate.setStyle("-fx-text-fill: orange;");
        } else {
            successRate.setStyle("-fx-text-fill: green;");
        }
    }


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
    public static String track1 , nameR1 , numberR1 , zoneR1 , adressR1 , weightR1 , dateR1 , priceR1 , descriptionR1 ;
    @FXML
    void Submit(ActionEvent event) {
        String nameR= Name.getText();
        String numberR= Number.getText();
        String zoneR= SelectZone.getSelectionModel().getSelectedItem();
        String adressR= Adress.getText();
        int weightR= x ;
        int track = trackingNo();
        String descriptionR =  description.getText();
        String moneyR = money.getText();
        Courier courier = new Courier( track , nameR , numberR , zoneR , adressR , weightR , "Booked" , 1 , Umail , moneyR);
        LocalDate today = LocalDate.now();
        String date = today.toString();
        track1 = String.valueOf(track);
        nameR1 = nameR;
        numberR1 = numberR;
        zoneR1 = zoneR;
        adressR1 = adressR;
        weightR1 = String.valueOf(weightR);
        dateR1 = date;
        priceR1 = moneyR;
        descriptionR1 = descriptionR;

        // Check All fillup or not

        // Check if sufficient money have in wallet or not
        double need = weightR*curPkg;
        double have = userHomeController.updateBalance();

        if ( need <= have){
            userService.insertCourier(courier);
            alert.setTitle("Success");
            alert.setHeaderText(null);
            alert.setContentText("Successfully Added Courier");
            alert.showAndWait();

            Transaction transaction = new Transaction(date , String.valueOf(need) , "Courier Fee" , Umail , "2");
            userService.insertTransiction(transaction);
            HelloApplication.changeScene("userInvoice");
        }
        else {
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Insufficient Balance");
            alert.showAndWait();
            HelloApplication.changeScene("userDeshboard");
        }
    }

    double curPkg;
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        percentSign.setVisible(false);
        successRate.setVisible(false);
        ObservableList<String> zoneList = FXCollections.observableArrayList();
        zoneList.add("Uttara");
        zoneList.add("Mirpur");
        zoneList.add("Tejgaon");
        zoneList.add("Jatrabari");
        SelectZone.setItems(zoneList);


        try{
            Connection connection = connectionSingleton.getConnection();
            String query = "SELECT * FROM updatePrice";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();
            while(resultSet.next()){
                curPkg = Double.parseDouble(resultSet.getString("upKg"));
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
