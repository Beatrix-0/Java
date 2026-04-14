module bd.edu.seu.temoproject {
    requires javafx.controls;
    requires javafx.fxml;


    opens bd.edu.seu.temoproject to javafx.fxml;
    exports bd.edu.seu.temoproject;
}