package bd.edu.seu.couriermanagmentsystem.User.userDeshboard.Features;

import bd.edu.seu.couriermanagmentsystem.HelloApplication;
import bd.edu.seu.couriermanagmentsystem.User.Model.Transaction;
import bd.edu.seu.couriermanagmentsystem.User.UserService.userService;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.PieChart;
import javafx.scene.control.*;

import java.net.URL;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

import static bd.edu.seu.couriermanagmentsystem.User.loginAndRegister.userLoginController.Umail;

public class userHomeController implements Initializable {

    @FXML
    private Label balance;

    @FXML
    private TableColumn<Transaction, String> colAmount;

    @FXML
    private TableColumn<Transaction, String> colDate;

    @FXML
    private TableColumn<Transaction, String> colType;

    @FXML
    private PieChart courierStatsChart;

    @FXML
    private TextField depositAmount;

    @FXML
    private TextField withdrawAmount;

    @FXML
    private TableView<Transaction> transactionTableData;

    ObservableList<Transaction> transactions = FXCollections.observableArrayList();
    static userService userService = new userService();
    Alert alert = new Alert(Alert.AlertType.INFORMATION);

    @FXML
    void Deposit(ActionEvent event) {
        String amount = depositAmount.getText();
        if (amount.equals("") || Double.parseDouble(amount) < 0.0 ) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Please enter a valid amount.");
            alert.showAndWait();
        }
        else {
            LocalDate today = LocalDate.now();
            String date = today.toString();
            String type = "Wallet Cash In";
            String check = "1";
            String mail = Umail;
            Transaction transaction = new Transaction(date , amount , type , mail  , check);
            userService.insertTransiction(transaction);
            transactionTableData.getItems().add(transaction);
            alert.setTitle("Success");
            alert.setHeaderText(null);
            alert.setContentText("Balance successfully added.");
            alert.showAndWait();
            balance.setText(String.valueOf(updateBalance()));
            HelloApplication.changeScene("userDeshboard");
        }

    }

    public static double updateBalance() {
        List<Transaction> tmp = userService.getTransactions();
        double cashIn = tmp.stream().filter(c -> c.getUserEmail().equals(Umail) && c.getUserCheck().equals("1")).mapToDouble(c -> Double.parseDouble(c.getUserAmount())).sum();

        double cashOut = tmp.stream().filter(c -> c.getUserEmail().equals(Umail) && c.getUserCheck().equals("2")).mapToDouble(c -> Double.parseDouble(c.getUserAmount())).sum();

        double totalBalance = cashIn - cashOut;
        return totalBalance;
    }


@FXML
void Withdraw(ActionEvent event) {
    String amountText = withdrawAmount.getText().trim();
    if (amountText.isEmpty()) {
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText("Please enter a valid amount.");
        alert.showAndWait();
        return;
    }
    try {
        double withdrawAmount = Double.parseDouble(amountText);

        if (withdrawAmount <= 0) {
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Amount must be a positive number.");
            alert.showAndWait();
            return;
        }

        double curBalamce = updateBalance();
        if (withdrawAmount > curBalamce) {
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Insufficient balance.");
            alert.showAndWait();
            return;
        }

            LocalDate today = LocalDate.now();
            String date = today.toString();
            String type = "Wallet Cash Out";
            String check = "2";
            String mail = Umail;
            Transaction transaction = new Transaction(date , Double.toString(withdrawAmount) , type , mail  , check);
            userService.insertTransiction(transaction);
            transactionTableData.getItems().add(transaction);
            alert.setTitle("Success");
            alert.setHeaderText(null);
            alert.setContentText("Withdraw Complete successfully.");
            alert.showAndWait();
            HelloApplication.changeScene("userDeshboard");

    } catch (NumberFormatException e) {
        e.printStackTrace();
    }
}

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colDate.setCellValueFactory(c->new SimpleStringProperty(c.getValue().getUserDate()));
        colAmount.setCellValueFactory(c->new SimpleStringProperty(c.getValue().getUserAmount()));
        colType.setCellValueFactory(c->new SimpleStringProperty(c.getValue().getUserType()));
        try {
            List<Transaction> tmp = userService.getTransactions();
            List<Transaction> filterTranaction = tmp.stream().filter(t -> t.getUserEmail().equals(Umail)).collect(Collectors.toList());
            transactions.clear();
            transactions.addAll(filterTranaction);
            transactionTableData.setItems(transactions);

            double cashIn = tmp.stream()
                    .filter(c -> c.getUserEmail().equals(Umail) && c.getUserCheck().equals("1"))
                    .mapToDouble(c -> Double.parseDouble(c.getUserAmount()))
                    .sum();

            double cashOut = tmp.stream()
                    .filter(c -> c.getUserEmail().equals(Umail) && c.getUserCheck().equals("2"))
                    .mapToDouble(c -> Double.parseDouble(c.getUserAmount()))
                    .sum();

            double totalBalance = cashIn - cashOut;
            System.out.println(totalBalance);
            double roundedBalance = Math.round(totalBalance * 100.0) / 100.0;
            balance.setText(String.valueOf(roundedBalance));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
