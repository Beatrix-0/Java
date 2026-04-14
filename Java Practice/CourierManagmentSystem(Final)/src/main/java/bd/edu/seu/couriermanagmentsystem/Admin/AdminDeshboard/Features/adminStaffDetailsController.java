package bd.edu.seu.couriermanagmentsystem.Admin.AdminDeshboard.Features;

import bd.edu.seu.couriermanagmentsystem.Employee.Model.Employe;
import bd.edu.seu.couriermanagmentsystem.Employee.Service.employeService;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

public class adminStaffDetailsController implements Initializable {

    @FXML
    private TableColumn<Employe, String> colAddress1;

    @FXML
    private TableColumn<Employe, String> colEmail1;

    @FXML
    private TableColumn<Employe, String> colName1;

    @FXML
    private TableColumn< Employe, Number> colNo1;

    @FXML
    private TableColumn<Employe, String> colPhone1;

    @FXML
    private TableColumn<Employe, String> colStatus1;

    @FXML
    private TableColumn<Employe, String> colZone1;

    @FXML
    private TableView<Employe> staffApprovalDataTable1;

    ObservableList<Employe> employeList1 = FXCollections.observableArrayList();
    employeService employeService = new employeService();

    @FXML
    private TextField searchField;

    @FXML
    private ComboBox<String> filterZoneCombo;

    @FXML
    void search(KeyEvent event) {
        String searchValue = searchField.getText().trim().toLowerCase();
        ObservableList<Employe> filterList = FXCollections.observableArrayList();
        for (Employe employe : employeList1) {
            if ( employe.getEmpZone().toLowerCase().contains(searchValue) || employe.getEmpName().toLowerCase().contains(searchValue) || employe.getEmpPhone().toLowerCase().contains(searchValue) ) {
                filterList.add(employe);
            }
        }
        staffApprovalDataTable1.setItems(filterList);
    }

    String boxSelect;

    @FXML
    void zoneSelect(ActionEvent event) {
        boxSelect = filterZoneCombo.getSelectionModel().getSelectedItem().toString();
    }

    @FXML
    void searchFilter(KeyEvent event) {
        if (boxSelect == null || boxSelect.isEmpty()) return;

        String searchValue = boxSelect.trim().toLowerCase();
        ObservableList<Employe> filterList = FXCollections.observableArrayList();

        for (Employe employe : employeList1) {
            if (employe.getEmpZone().toLowerCase().contains(searchValue)) {
                filterList.add(employe);
            }
        }

        staffApprovalDataTable1.setItems(filterList);
    }



    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colNo1.setCellValueFactory(c -> new SimpleIntegerProperty(staffApprovalDataTable1.getItems().indexOf(c.getValue()) + 1));
        colName1.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getEmpName()));
        colEmail1.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getEmpEmail()));
        colPhone1.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getEmpPhone()));
        colZone1.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getEmpZone()));
        colAddress1.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getEmpAddress()));
        colStatus1.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEmpStatus()));

        try{
            List<Employe> allEmploye = employeService.getAll();
            List<Employe> filteredCouriers = allEmploye.stream().filter(c -> c.getEmpcheck() == 2).collect(Collectors.toList());
            employeList1.clear();
            employeList1.addAll(filteredCouriers);
            staffApprovalDataTable1.setItems(employeList1);
        }catch(Exception e){
            e.printStackTrace();
            System.out.println("Problem in adminStaffApproveController");
        }

        ObservableList<String> ZoneOptions = FXCollections.observableArrayList();
        ZoneOptions.add("Uttara");
        ZoneOptions.add("Mohakhali");
        ZoneOptions.add("Tejgaon");
        ZoneOptions.add("Jatrabari");
        filterZoneCombo.setItems(ZoneOptions);
    }
}
