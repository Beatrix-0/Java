package bd.edu.seu.practiceproject.Controller;

import bd.edu.seu.practiceproject.HelloApplication;
import bd.edu.seu.practiceproject.Model.Product;
import bd.edu.seu.practiceproject.Service.productService;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.paint.Color;

import javax.swing.plaf.synth.SynthDesktopIconUI;
import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class homePageController implements Initializable {

    @FXML
    private TableColumn<Product, Number> ColPrice;

    @FXML
    private TableColumn<Product, String> ColBirthday;

    @FXML
    private TableColumn<Product, Number> ColQuantity;

    @FXML
    private TableColumn<Product, String> Colchoice;

    @FXML
    private TextField ProdunctPrice;

    @FXML
    private DatePicker birthday;

    @FXML
    private ColorPicker chooseColour;

    @FXML
    private ComboBox<String> chooseSize;

    @FXML
    private CheckBox enable;

    @FXML
    private RadioButton no;

    @FXML
    private ToggleGroup ok;

    @FXML
    private TableView<Product> productDataTable;

    @FXML
    private Spinner<Integer> quantity;
    SpinnerValueFactory<Integer> svf = new SpinnerValueFactory.IntegerSpinnerValueFactory(-100 , 200 , 0 );

    @FXML
    private Slider range;

    @FXML
    private RadioButton yes;

    productService productService = new productService();
    ObservableList<Product> productList = FXCollections.observableArrayList();

    @FXML
    void Insert(ActionEvent event) {
        double price = Double.parseDouble(ProdunctPrice.getText());
        String choice = chooseSize.getValue();
        Color col = chooseColour.getValue();
        double prange = range.getValue();
        LocalDate lc = birthday.getValue();
        String birth = lc.toString();
        int quantity = svf.getValue();
        String op ;
        if ( yes.isSelected()){
            op = "yes";
        }
        else {
            op = "No";
        }

        String EanbleCheck;
        if(enable.isSelected()){
            EanbleCheck = "Enable";
        }
        else {
            EanbleCheck = "Disable";
        }

        Product product = new Product( choice , birth , quantity , price);
        productService.insert(product);
        productList.add(product);
    }

    @FXML
    void Scene2(ActionEvent event) {
        HelloApplication.changeScene("secondScene");
    }

    @FXML
    void Update(ActionEvent event) {
        double price = Double.parseDouble(ProdunctPrice.getText());
        String choice = chooseSize.getValue();
        Color col = chooseColour.getValue();
        double prange = range.getValue();
        LocalDate lc = birthday.getValue();
        String birth = lc.toString();
        int quantity = svf.getValue();
        String op ;
        if ( yes.isSelected()){
            op = "yes";
        }
        else {
            op = "No";
        }

        String EanbleCheck;
        if(enable.isSelected()){
            EanbleCheck = "Enable";
        }
        else {
            EanbleCheck = "Disable";
        }

        Product product = new Product( choice , birth , quantity , price);
        productService.update(product);
        HelloApplication.changeScene("homePage");

    }

    @FXML
    void Delete(ActionEvent event) {
        double price = Double.parseDouble(ProdunctPrice.getText());
        String choice = chooseSize.getValue();
        Color col = chooseColour.getValue();
        double prange = range.getValue();
        LocalDate lc = birthday.getValue();
        String birth = lc.toString();
        int quantity = svf.getValue();
        String op ;
        if ( yes.isSelected()){
            op = "yes";
        }
        else {
            op = "No";
        }

        String EanbleCheck;
        if(enable.isSelected()){
            EanbleCheck = "Enable";
        }
        else {
            EanbleCheck = "Disable";
        }

        Product product = new Product( choice , birth , quantity , price);
        productService.delete(product);
        HelloApplication.changeScene("homePage");
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        quantity.setValueFactory(svf);

        ObservableList<String> choieData = FXCollections.observableArrayList();
        choieData.add("Big");
        choieData.add("Small");
        choieData.add("Medium");
        chooseSize.setItems(choieData);

        Colchoice.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getChoice()));
        ColBirthday.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getBirthday()));
        ColQuantity.setCellValueFactory(c->new SimpleIntegerProperty(c.getValue().getQuantity()));
        ColPrice.setCellValueFactory(c->new SimpleDoubleProperty(c.getValue().getPrice()));

        try{
            productList.addAll(productService.getAll());
        }catch (Exception ex ){
            ex.printStackTrace();
        }
        productDataTable.setItems(productList);

    }
}
