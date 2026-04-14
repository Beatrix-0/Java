module bd.edu.seu.siam {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens bd.edu.seu.siam to javafx.fxml;
    exports bd.edu.seu.siam;

    opens bd.edu.seu.siam.Model to javafx.fxml;
    exports bd.edu.seu.siam.Model;

    opens bd.edu.seu.siam.Service to javafx.fxml;
    exports bd.edu.seu.siam.Service;

    opens bd.edu.seu.siam.Interface to javafx.fxml;
    exports bd.edu.seu.siam.Interface;

    opens bd.edu.seu.siam.Controller to javafx.fxml;
    exports bd.edu.seu.siam.Controller;

    opens bd.edu.seu.siam.Utill to javafx.fxml;
    exports bd.edu.seu.siam.Utill;
}