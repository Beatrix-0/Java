module bd.edu.seu.classtest {
    requires javafx.controls;
    requires javafx.fxml;


    opens bd.edu.seu.classtest to javafx.fxml;
    exports bd.edu.seu.classtest;
}