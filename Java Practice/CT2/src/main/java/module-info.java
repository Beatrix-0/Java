module bd.edu.seu.ct2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens bd.edu.seu.ct2 to javafx.fxml;
    exports bd.edu.seu.ct2;
}