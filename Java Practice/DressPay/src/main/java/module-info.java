module bd.edu.seu.dresspay {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens bd.edu.seu.dresspay to javafx.fxml;
    exports bd.edu.seu.dresspay;
}