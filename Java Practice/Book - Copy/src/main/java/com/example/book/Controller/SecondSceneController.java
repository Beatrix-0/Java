package com.example.book.Controller;

import com.example.book.HelloApplication;
import com.example.book.model.Book;
import com.example.book.services.BookService;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;

import java.net.URL;
import java.util.ResourceBundle;

public class SecondSceneController implements Initializable {

    @FXML
    private TableView<Book> bookTabel;

    @FXML
    private TableColumn<Book, String> colAuthor;

    @FXML
    private TableColumn<Book, String> colBook;

    @FXML
    private TableColumn<Book, Number> colPrice;

    @FXML
    private TextField searchField;
    private ObservableList<Book> booklist;

    @FXML
    void backEvent(ActionEvent event) {
        HelloApplication.Changescene("book");

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colBook.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getBookname()));
        colAuthor.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getAuthorname()));
        colPrice.setCellValueFactory(c -> new SimpleDoubleProperty(c.getValue().getPrice()));
        booklist = FXCollections.observableArrayList();
        try {
            BookService bookService = new BookService();
            booklist.addAll(bookService.getAll());
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Failed to load book list from database");
        }

        bookTabel.setItems(booklist);
    }

    @FXML
    void SearchEvent(KeyEvent event) {
-*

    }
}
