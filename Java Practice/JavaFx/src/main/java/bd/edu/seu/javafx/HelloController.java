package bd.edu.seu.ct4.Contoller;

import bd.edu.seu.ct4.Model.Book;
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

public class bookController implements Initializable {

    @FXML
    private TextField bookName;

    @FXML
    private TextField bookPrice;

    @FXML
    private TextField bookQuantity;

    @FXML
    private TableView<Book> bookTableData;

    @FXML
    private TextField bookTitle;

    @FXML
    private TableColumn<Book, Number> priceColumn;

    @FXML
    private TableColumn<Book, Number> quantityColumn;

    @FXML
    private TableColumn<Book, String> titleColumn;

    @FXML
    void Save(ActionEvent event) {
        String bookName = this.bookName.getText();
        Double bookPrice = Double.parseDouble(this.bookPrice.getText());
        int bookQuantity = Integer.parseInt(this.bookQuantity.getText());
        String bookTitle = this.bookTitle.getText();

        Book book = new Book(bookTitle , bookPrice , bookQuantity);
    }

    ObservableList<Book> bookData = FXCollections.observableArrayList();
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        titleColumn.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTitle()));
        priceColumn.setCellValueFactory(c -> new SimpleDoubleProperty(c.getValue().getPrice()));
        quantityColumn.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getQuantity()));


    }
}
