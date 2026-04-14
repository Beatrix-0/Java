module bd.edu.seu.ct4 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.desktop;


    opens bd.edu.seu.ct4 to javafx.fxml;
    exports bd.edu.seu.ct4;

    opens bd.edu.seu.ct4.Contoller to javafx.fxml;
    exports bd.edu.seu.ct4.Contoller;

    opens bd.edu.seu.ct4.Model to javafx.fxml;
    exports bd.edu.seu.ct4.Model ;

    opens bd.edu.seu.ct4.Interface to javafx.fxml;
    exports bd.edu.seu.ct4.Interface ;

    opens bd.edu.seu.ct4.Util to javafx.fxml;
    exports bd.edu.seu.ct4.Util ;

    opens bd.edu.seu.ct4.Service to javafx.fxml;
    exports bd.edu.seu.ct4.Service ;
}