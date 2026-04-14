package bd.edu.seu.ct1;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;

import javax.swing.*;
import java.net.URL;
import java.util.ResourceBundle;

public class admissionFormController implements Initializable {

    @FXML
    private TextArea description;
    @FXML
    private CheckBox checkPaper;

    @FXML
    private PasswordField password;

    @FXML
    private RadioButton male;
    @FXML
    private RadioButton female;

    @FXML
    private ChoiceBox<String> subjectChoice;
    @FXML
    private ListView<String> allData;
    @FXML
    ObservableList<String> dataOPtions;

    @FXML
    private TextField username;

    String s_agree ="Not Agree";
    @FXML
    void agree(ActionEvent event) {
        if(checkPaper.isSelected()){
            s_agree ="Agree";
        }
    }

    String s_gender = "No selection";
    @FXML
    void gender() {
        if(male.isSelected()){
            s_gender = "male";
        }
        else {
            s_gender = "female";
        }
    }

    @FXML
    void finalSign(ActionEvent event) {
        String s_name =username.getText();
        String s_password =password.getText();
        String s_description =description.getText();
        String value = s_name + " " + s_password + " " + s_description + " " + s_gender + " " + s_agree;
        System.out.println(value);
        dataOPtions.add(value);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        ObservableList<String> options = FXCollections.observableArrayList();
        options.add("CSE");
        options.add("EEE");
        subjectChoice.setItems(options);

        dataOPtions = FXCollections.observableArrayList();
        allData.setItems(dataOPtions);
    }
}
