package bd.edu.seu.ct2;

import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class TempController implements Initializable {

    @FXML
    private TextField price;

    @FXML
    private TextField productId;

    @FXML
    private TextField produnctName;

    @FXML
    private TextField unite;
    @FXML
    private TableView<Product>allData;
    @FXML
    private TableColumn<Product, String> idColumn;
    @FXML
    private TableColumn<Product, String> nameColumn;
    @FXML
    private TableColumn<Product, Number> unitColumn;
    @FXML
    private TableColumn<Product, Number> priceColumn;
    @FXML
    private TableColumn<Product, Number> totalColumn;

    @FXML
    ObservableList<Product> tmpData;

    @FXML
    void goToList(ActionEvent event) {
        double P_price = Double.parseDouble(price.getText());
        int p_unit = Integer.parseInt(unite.getText());
        System.out.println(P_price + " " + p_unit + " " + productId.getText() + " " + produnctName.getText());
        Product produnct = new Product(produnctName.getText() , productId.getText() , P_price , p_unit , P_price*p_unit);
        tmpData.add(produnct);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        idColumn.setCellValueFactory(cell ->new SimpleStringProperty(cell.getValue().getId()));
        nameColumn.setCellValueFactory(cell->new SimpleStringProperty(cell.getValue().getName()));
        unitColumn.setCellValueFactory(cell-> new SimpleIntegerProperty(cell.getValue().getUnit()));
        priceColumn.setCellValueFactory(cell-> new SimpleDoubleProperty(cell.getValue().getPrice()));
        totalColumn.setCellValueFactory(cell -> new SimpleDoubleProperty(cell.getValue().getTotal()));

        tmpData = FXCollections.observableArrayList();
        allData.setItems(tmpData);
    }
}
