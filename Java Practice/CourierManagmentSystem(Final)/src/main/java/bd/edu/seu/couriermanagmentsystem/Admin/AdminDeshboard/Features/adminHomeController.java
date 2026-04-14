package bd.edu.seu.couriermanagmentsystem.Admin.AdminDeshboard.Features;

import bd.edu.seu.couriermanagmentsystem.Employee.Model.Employe;
import bd.edu.seu.couriermanagmentsystem.Employee.Service.employeService;
import bd.edu.seu.couriermanagmentsystem.HelloApplication;
import bd.edu.seu.couriermanagmentsystem.User.Model.Courier;
import bd.edu.seu.couriermanagmentsystem.User.Model.User;
import bd.edu.seu.couriermanagmentsystem.User.UserService.userService;
import bd.edu.seu.couriermanagmentsystem.utill.connectionSingleton;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;
import java.util.ResourceBundle;

public class adminHomeController implements Initializable {

    @FXML
    private Label codCollect;

    @FXML
    private Label codPending;

    @FXML
    private Label revenue;

    @FXML
    private Label text1;

    @FXML
    private Label text2;

    @FXML
    private Label text3;

    @FXML
    private TextField pricePerKgField;

    @FXML
    void updateKG(ActionEvent event) {
        double x = Double.parseDouble(pricePerKgField.getText());
        try{
            Connection connection = connectionSingleton.getConnection();
            String query = "UPDATE updatePrice SET upKg = ? WHERE name = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setDouble(1, x);
            preparedStatement.setString(2, "match");
            preparedStatement.executeUpdate();
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    userService userService = new userService();
    employeService empService = new employeService();
    double curPrice;
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        try{
            Connection connection = connectionSingleton.getConnection();
            String query = "SELECT * FROM updatePrice";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();
            while(resultSet.next()){
                curPrice = Double.parseDouble(resultSet.getString("price"));
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        List<Courier> tmpCourier = userService.getCourierList();
        List<Employe> tmpEmploye = empService.getAll();
        List<User> tmpUser = userService.getUserList();

        revenue.setText(String.valueOf(curPrice));

        double codPendingTotal = tmpCourier.stream().filter(c -> c.getCheck() == 2).mapToDouble(c -> Double.parseDouble(c.getCollectAmount())).sum();
        codPending.setText(String.valueOf(codPendingTotal));

        double codCollectTotal = tmpCourier.stream().filter(c -> c.getCheck() >= 3).mapToDouble(c -> Double.parseDouble(c.getCollectAmount())).sum();
        double roundedBalance = Math.round(codCollectTotal * 100.0) / 100.0;
        codCollect.setText(String.valueOf(roundedBalance));

        text1.setText(String.valueOf(tmpCourier.size()));
        text2.setText(String.valueOf(tmpEmploye.size()));
        text3.setText(String.valueOf(tmpUser.size()));
    }
}
