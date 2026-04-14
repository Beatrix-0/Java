module com.example.book {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.example.book to javafx.fxml;
    opens com.example.book.Controller to javafx.fxml;

    exports com.example.book;
    exports com.example.book.Controller;
}