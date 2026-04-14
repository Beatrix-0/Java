module bd.edu.seu.couriermanagmentsystem {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.desktop;
    requires kernel;
    requires layout;


    opens bd.edu.seu.couriermanagmentsystem to javafx.fxml;
    exports bd.edu.seu.couriermanagmentsystem;
    exports bd.edu.seu.couriermanagmentsystem.User.loginAndRegister;
    opens bd.edu.seu.couriermanagmentsystem.User.loginAndRegister to javafx.fxml;
    exports bd.edu.seu.couriermanagmentsystem.User.userDeshboard;
    opens bd.edu.seu.couriermanagmentsystem.User.userDeshboard to javafx.fxml;
    exports bd.edu.seu.couriermanagmentsystem.Admin.AdminloginAndRegister;
    opens bd.edu.seu.couriermanagmentsystem.Admin.AdminloginAndRegister to javafx.fxml;
    exports bd.edu.seu.couriermanagmentsystem.Employee.EmployeeLoginAndRegister;
    opens bd.edu.seu.couriermanagmentsystem.Employee.EmployeeLoginAndRegister to javafx.fxml;
    exports bd.edu.seu.couriermanagmentsystem.Employee.EmployeeDeshboard;
    opens bd.edu.seu.couriermanagmentsystem.Employee.EmployeeDeshboard to javafx.fxml;
    exports bd.edu.seu.couriermanagmentsystem.Employee.EmployeeDeshboard.Features;
    opens bd.edu.seu.couriermanagmentsystem.Employee.EmployeeDeshboard.Features to javafx.fxml;
    exports bd.edu.seu.couriermanagmentsystem.User.userDeshboard.Features;
    opens bd.edu.seu.couriermanagmentsystem.User.userDeshboard.Features to javafx.fxml;
    exports bd.edu.seu.couriermanagmentsystem.Admin.AdminDeshboard;
    opens bd.edu.seu.couriermanagmentsystem.Admin.AdminDeshboard to javafx.fxml;
    exports bd.edu.seu.couriermanagmentsystem.Admin.AdminDeshboard.Features;
    opens bd.edu.seu.couriermanagmentsystem.Admin.AdminDeshboard.Features to javafx.fxml;
    exports bd.edu.seu.couriermanagmentsystem.utill;
    opens bd.edu.seu.couriermanagmentsystem.utill to javafx.fxml;
//    exports bd.edu.seu.couriermanagmentsystem.Admin;
//    opens bd.edu.seu.couriermanagmentsystem.Admin to javafx.fxml;
//    exports bd.edu.seu.couriermanagmentsystem.User;
//    opens bd.edu.seu.couriermanagmentsystem.User to javafx.fxml;

}