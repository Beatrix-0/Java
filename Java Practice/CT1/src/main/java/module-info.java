module bd.edu.seu.ct1 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens bd.edu.seu.ct1 to javafx.fxml;
    exports bd.edu.seu.ct1;
}