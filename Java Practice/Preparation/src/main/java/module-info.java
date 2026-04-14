module bd.edu.seu.preparation {
    requires javafx.controls;
    requires javafx.fxml;


    opens bd.edu.seu.preparation to javafx.fxml;
    exports bd.edu.seu.preparation;
}