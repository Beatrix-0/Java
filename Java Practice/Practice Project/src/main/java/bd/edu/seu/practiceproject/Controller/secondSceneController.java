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
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;


import java.net.URL;
import java.time.LocalDate;
import java.util.OptionalDouble;
import java.util.ResourceBundle;

public class secondSceneController implements Initializable {

    @FXML
    private TextField ProdunctPrice;

    @FXML
    private ComboBox<String> chooseSize;

    @FXML
    private TableColumn<Product, String> ColBirthday;

    @FXML
    private TableColumn<Product, Number> ColPrice;

    @FXML
    private TableColumn<Product, Number> ColQuantity;

    @FXML
    private TableColumn<Product, String> Colchoice;

    @FXML
    private Button two;
    @FXML
    private Button one;

    @FXML
    private TableView<Product> productDataTable;

    productService productService = new productService();
    ObservableList<Product> productList = FXCollections.observableArrayList();

    @FXML
    private TextField searchBar;

    @FXML
    void search(KeyEvent event) {
        String searchValue = searchBar.getText().trim().toLowerCase();
        ObservableList<Product> filterList = FXCollections.observableArrayList();
        for (Product product : productList) {
            if ( product.getChoice().toLowerCase().contains(searchValue)){
                filterList.add(product);
            }
        }
        productDataTable.setItems(filterList);
    }

    double cnt = productList.stream().map(Product ::getPrice ).count();
    long sum = productList.stream().filter(s->s.getPrice() > 2.0 ).mapToLong(Product ::getQuantity).sum();
//    OptionalDouble chk = productList.stream().filter(s->s.getQuantity() > 2 ).mapToDouble(Product::getPrice).average();
//
//    OptionalDouble chk  = productList.stream().mapToDouble(Product::getPrice).average();
//        if ( chk.isPresent() ){
//        Double avg = chk.getAsDouble();
//        System.out.println(avg);
//    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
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

        ObservableList<String> choieData = FXCollections.observableArrayList();
        choieData.add("Big");
        choieData.add("Small");
        choieData.add("Medium");
        chooseSize.setItems(choieData);
    }

    //productService productService1 = new productService();
    @FXML
    void Delete(ActionEvent event) {
        Product product = productDataTable.getSelectionModel().getSelectedItem();
        if ( product != null ){
           // productList.remove(product);
            productService.delete(product);
            HelloApplication.changeScene("secondScene");
        }
    }

    @FXML
    void Update(ActionEvent event) {
        double price = Double.parseDouble(ProdunctPrice.getText().trim());
        String birth = "Temporary Birthday";
        int quant = 200;
        String choice = chooseSize.getValue().toString();

        Product product = new Product( choice , birth , quant , price );
        productService.update(product);
        HelloApplication.changeScene("secondScene");

    }

    @FXML
    void modify(MouseEvent event) {
     Product product = productDataTable.getSelectionModel().getSelectedItem();
     if(product != null){
         String choice = product.getChoice();
         double price = product.getPrice();
         int quantity = product.getQuantity();
         String birthday = product.getBirthday();
         Product old = new Product ( choice , birthday , quantity , price);
//         System.out.printf(choice+" "+price+" "+quantity+" "+birthday);
         one.setVisible(true);
         two.setVisible(true);
         ProdunctPrice.setVisible(true);
         chooseSize.setVisible(true);
     }

    }

}
