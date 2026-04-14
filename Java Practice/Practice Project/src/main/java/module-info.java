module bd.edu.seu.practiceproject {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.desktop;


    opens bd.edu.seu.practiceproject to javafx.fxml;
    exports bd.edu.seu.practiceproject;
    exports bd.edu.seu.practiceproject.Controller;
    opens bd.edu.seu.practiceproject.Controller to javafx.fxml;
}