package bd.edu.seu.ct4.Contoller;

import bd.edu.seu.ct4.HelloApplication;
import bd.edu.seu.ct4.Model.Book;
import bd.edu.seu.ct4.Service.bookService;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableArray;
import javafx.collections.ObservableList;
import javafx.collections.ObservableListBase;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;

import java.net.URL;
import java.util.ResourceBundle;

public class bookController implements Initializable {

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

    bookService bookService = new bookService();
    ObservableList<Book> bookData ;

    @FXML
    void Save(ActionEvent event) {
        String title = bookTitle.getText();
        double price = Double.parseDouble(bookPrice.getText());
        int quantity = Integer.parseInt(bookQuantity.getText());

        Book book = new Book ( title , price , quantity);
        bookService.insert(book);
        bookData.add(book);
    }

    @FXML
    void Update(ActionEvent event) {
        String title = bookTitle.getText();
        double price = Double.parseDouble(bookPrice.getText());
        int quantity = Integer.parseInt(bookQuantity.getText());

        Book book = new Book ( title , price , quantity);
        bookService.update(book);
        HelloApplication.changeScene("bookNamePage");
    }

    @FXML
    void Delete(ActionEvent event) {
        String title = bookTitle.getText();
        double price = Double.parseDouble(bookPrice.getText());
        int quantity = Integer.parseInt(bookQuantity.getText());

        Book book = new Book ( title , price , quantity);
        bookService.delete(book);
        HelloApplication.changeScene("bookNamePage");
    }

    @FXML
    private TextField searchArea;

    @FXML
    void searchArea(KeyEvent event) {
        String SearchValue = searchArea.getText();
       // System.out.println(SearchValue);
        ObservableList<Book> filterList = FXCollections.observableArrayList();
        for (Book bookDatum : bookData) {
            if ( bookDatum.getTitle().startsWith(SearchValue) || bookDatum.getTitle().contains(SearchValue)){
                filterList.add(bookDatum);
            }
        }
        bookTableData.setItems(filterList);

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        titleColumn.setCellValueFactory(c->new SimpleStringProperty(c.getValue().getTitle()));
        priceColumn.setCellValueFactory(c->new SimpleDoubleProperty(c.getValue().getPrice()));
        quantityColumn.setCellValueFactory(c->new SimpleIntegerProperty(c.getValue().getQuantity()));
        bookData = FXCollections.observableArrayList();

        try{
            bookData.addAll(bookService.getAll());
        }catch (Exception ex ){
            ex.printStackTrace();
        }
        bookTableData.setItems(bookData);
    }
}
