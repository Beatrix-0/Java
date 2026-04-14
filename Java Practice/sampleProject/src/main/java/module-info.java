module bd.edu.seu.sampleproject {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens bd.edu.seu.sampleproject to javafx.fxml;
    exports bd.edu.seu.sampleproject;

    exports bd.edu.seu.sampleproject.Controller;
    opens bd.edu.seu.sampleproject.Controller to javafx.fxml;

    exports bd.edu.seu.sampleproject.Model;
    opens bd.edu.seu.sampleproject.Model to javafx.fxml;

    exports bd.edu.seu.sampleproject.util;
    opens bd.edu.seu.sampleproject.util to javafx.fxml;

    exports bd.edu.seu.sampleproject.Interface;
    opens bd.edu.seu.sampleproject.Interface to javafx.fxml;

}