module bd.edu.seu.tempproject {
    requires javafx.controls;
    requires javafx.fxml;


    opens bd.edu.seu.tempproject to javafx.fxml;
    exports bd.edu.seu.tempproject;
}