module bd.edu.seu.new_one {
    requires javafx.controls;
    requires javafx.fxml;


    opens bd.edu.seu.new_one to javafx.fxml;
    exports bd.edu.seu.new_one;
    exports bd.edu.seu.new_one.first;
    opens bd.edu.seu.new_one.first to javafx.fxml;
    exports bd.edu.seu.new_one.second;
    opens bd.edu.seu.new_one.second to javafx.fxml;
}