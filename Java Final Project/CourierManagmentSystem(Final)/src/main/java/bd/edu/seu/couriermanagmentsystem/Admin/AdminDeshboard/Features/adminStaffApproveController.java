package bd.edu.seu.couriermanagmentsystem.Admin.AdminDeshboard.Features;

import bd.edu.seu.couriermanagmentsystem.Employee.Model.Employe;
import bd.edu.seu.couriermanagmentsystem.Employee.Service.employeService;
import bd.edu.seu.couriermanagmentsystem.HelloApplication;
import bd.edu.seu.couriermanagmentsystem.User.Model.Courier;
import bd.edu.seu.couriermanagmentsystem.utill.connectionSingleton;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.input.MouseEvent;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

public class adminStaffApproveController implements Initializable {

    @FXML
    private Button approve;

    @FXML
    private Button reject;

    @FXML
    private TableColumn<Employe, String> colAction;

    @FXML
    private TableColumn<Employe, String> colAddress;

    @FXML
    private TableColumn<Employe, String> colEmail;

    @FXML
    private TableColumn<Employe, String> colName;

    @FXML
    private TableColumn< Employe, Number> colNo;

    @FXML
    private TableColumn<Employe, String> colPhone;

    @FXML
    private TableColumn<Employe, String> colStatus;

    @FXML
    private TableColumn<Employe, String> colZone;

    @FXML
    private TableView<Employe> staffApprovalDataTable;

    employeService employeService = new employeService();
    ObservableList<Employe> employeList = FXCollections.observableArrayList();
    Alert alert = new Alert(Alert.AlertType.INFORMATION);

    @FXML
    void approve(ActionEvent event) {
        try{
            Connection connection = connectionSingleton.getConnection();
            String query = "UPDATE employeinfo SET empStatus = ? , empcheck = ?  WHERE empEmail = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1 , "Approved");
            preparedStatement.setInt(2 , 2 );
            preparedStatement.setString(3 , email);
            preparedStatement.executeUpdate();
            alert.setTitle("Approved");
            alert.setHeaderText(null);
            alert.setContentText("Employee Approved");
            alert.showAndWait();
            System.out.println("Employee Approved");
            HelloApplication.changeScene("adminDeshboardPage");
        } catch (Exception ex ){
            ex.printStackTrace();
            System.out.println("Problem in adminStaffApproveController");
        }
    }

    @FXML
    void reject(ActionEvent event) {
        try{
            Connection connection = connectionSingleton.getConnection();
            String query = "DELETE FROM employeinfo WHERE empEmail = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1 , email);
            preparedStatement.executeUpdate();
            alert.setTitle("Rejected");
            alert.setHeaderText(null);
            alert.setContentText("Employee Rejected");
            alert.showAndWait();
            System.out.println("Employee Rejected");
            HelloApplication.changeScene("adminDeshboardPage");
        } catch (Exception ex ){
            ex.printStackTrace();
            System.out.println("Problem in adminStaffApproveController");
        }
    }

    String email ;
    @FXML
    void modify(MouseEvent event) {
        Employe emp = staffApprovalDataTable.getSelectionModel().getSelectedItem();
        if (emp != null) {
            email = emp.getEmpEmail();
            approve.setVisible(true);
            reject.setVisible(true);
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colNo.setCellValueFactory(c -> new SimpleIntegerProperty(staffApprovalDataTable.getItems().indexOf(c.getValue()) + 1));
        colName.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getEmpName()));
        colEmail.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getEmpEmail()));
        colPhone.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getEmpPhone()));
        colZone.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getEmpZone()));
        colAddress.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getEmpAddress()));
        colStatus.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEmpStatus()));
        colAction.setCellValueFactory(c->new SimpleStringProperty("Click"));

        try{
            List<Employe> allEmploye = employeService.getAll();
            List<Employe> filteredCouriers = allEmploye.stream().filter(c -> c.getEmpcheck() == 1).collect(Collectors.toList());
            employeList.clear();
            employeList.addAll(filteredCouriers);
            staffApprovalDataTable.setItems(employeList);
        }catch(Exception e){
            e.printStackTrace();
            System.out.println("Problem in adminStaffApproveController");
        }
    }
}
