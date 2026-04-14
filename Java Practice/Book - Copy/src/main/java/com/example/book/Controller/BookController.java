package com.example.book.Controller;

import com.example.book.HelloApplication;
import com.example.book.model.Book;
import com.example.book.services.BookService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

import java.security.Provider;
import java.sql.SQLException;

public class BookController {

    @FXML
    private TextField authorField;

    @FXML
    private TextField nameField;

    @FXML
    private TextField priceField;

    @FXML
    void saveEvent(ActionEvent event) {
        try {


            String book = nameField.getText();
            String author = authorField.getText();
            double price = Double.parseDouble(priceField.getText());


            System.out.println(book + " " + author + " " + price);
            Book books = new Book(book,author,Double.parseDouble(String.valueOf(price)));
            BookService bookService=new BookService();
            bookService.insert(books);
            Book book1=new Book(book,author,Double.parseDouble(String.valueOf(price)));
            BookService bookService1=new BookService();
            bookService1.update(book1);
          Book book2=new Book(book,author,price);
            BookService bookService2=new BookService();
            bookService2.delete("kobor");
            HelloApplication.Changescene("secondscene");


        }catch (Exception e){
            e.printStackTrace();
            System.out.println("failed to database connection");
        }
    }

}