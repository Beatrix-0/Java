package bd.edu.seu.couriermanagmentsystem.User.userInterface;

import bd.edu.seu.couriermanagmentsystem.User.Model.Courier;
import bd.edu.seu.couriermanagmentsystem.User.Model.Transaction;
import bd.edu.seu.couriermanagmentsystem.User.Model.User;

import java.util.List;

public interface userInterface {
    void insert( User user );
    void insertTransiction(Transaction transaction);
    List<Transaction> getTransactions();
    void update ( User user );
    void insertCourier( Courier courier );
    List<Courier> getCourierList();
    List<User> getUserList();
}
