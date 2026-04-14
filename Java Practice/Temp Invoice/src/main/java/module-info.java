module bd.edu.seu.invoice {
    requires javafx.controls;
    requires javafx.fxml;
    requires kernel;
    requires layout;


    opens bd.edu.seu.invoice to javafx.fxml;
    exports bd.edu.seu.invoice;
}