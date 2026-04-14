    package bd.edu.seu.sampleproject.Controller;

    import bd.edu.seu.sampleproject.Model.Product;
    import bd.edu.seu.sampleproject.service.productService;
    import javafx.beans.property.SimpleDoubleProperty;
    import javafx.beans.property.SimpleIntegerProperty;
    import javafx.beans.property.SimpleStringProperty;
    import javafx.collections.FXCollections;
    import javafx.collections.ObservableList;
    import javafx.event.ActionEvent;
    import javafx.fxml.FXML;
    import javafx.fxml.Initializable;
    import javafx.scene.control.Alert;
    import javafx.scene.control.TableColumn;
    import javafx.scene.control.TableView;
    import javafx.scene.control.TextField;

    import java.net.URL;
    import java.sql.SQLException;
    import java.util.ResourceBundle;

    public class ProductController implements Initializable {

        @FXML
        private TableColumn<Product, Number> idColumn;

        @FXML
        private TableColumn<Product, String> nameColumn;

        @FXML
        private TableColumn<Product, Number> priceColumn;

        @FXML
        private TextField productId;

        @FXML
        private TextField productName;

        @FXML
        private TextField productPrice;

        @FXML
        private TableView<Product> productTableData;

        ObservableList<Product> productData = FXCollections.observableArrayList();
        productService productService = new productService();

        @FXML
        void save(ActionEvent event) {
            int id = Integer.parseInt(productId.getText());
            String name = productName.getText();
            double price = Double.parseDouble(productPrice.getText());

            Product product = new Product(id, name, price);

            productService.insert(product);
            Product product1 = new Product(1, "Alu", 7.36);
            Product product2 = new Product(2, "Peyaj", 8.36);
            productService.insert(product2);
            productService.update(product1);
            productService.delete(product2);

            refreshTable();
            clearForm();

        }

        private void refreshTable() {
            try {
                productService productService = new productService();
                productData.setAll(productService.list());
            } catch (Exception e) {
                showAlert("Failed to load products from the database.");
                e.printStackTrace();
            }
        }

        private void clearForm() {
            productId.clear();
            productName.clear();
            productPrice.clear();
        }

        private void showAlert(String message) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Info");
            alert.setHeaderText(null);
            alert.setContentText(message);
            alert.showAndWait();
        }

        @Override
        public void initialize(URL url, ResourceBundle resourceBundle) {
            idColumn.setCellValueFactory(c-> new SimpleIntegerProperty(c.getValue().getId()));
            nameColumn.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getName()));
            priceColumn.setCellValueFactory(c-> new SimpleDoubleProperty(c.getValue().getPrice()));
            try{
                productData.addAll(productService.list());
            }catch( Exception ex ){
                ex.printStackTrace();
                System.out.println("Problem in Database");
            }
            productTableData.setItems(productData);
            refreshTable();
        }
    }
