package bd.edu.seu.couriermanagmentsystem.User.UserService;

import bd.edu.seu.couriermanagmentsystem.User.Model.Courier;
import bd.edu.seu.couriermanagmentsystem.User.Model.Transaction;
import bd.edu.seu.couriermanagmentsystem.User.Model.User;
import bd.edu.seu.couriermanagmentsystem.User.userInterface.userInterface;
import bd.edu.seu.couriermanagmentsystem.utill.connectionSingleton;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class userService implements userInterface {
    @Override
    public void insert(User user) {
        try {
            Connection connection = connectionSingleton.getConnection();
            String query = "INSERT INTO userdetails VALUES(? , ? , ? , ? , ? , ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1 , user.getUserName());
            preparedStatement.setString(2 , user.getUserEmail());
            preparedStatement.setString(3 , user.getUserNumber());
            preparedStatement.setString(4 , user.getUserAddress());
            preparedStatement.setString(5 , user.getUserBirthday());
            preparedStatement.setString(6, user.getPassword());
            preparedStatement.executeUpdate();
        }catch (SQLException ex ){
            ex.printStackTrace();
            System.out.println("Problem in userService");
        }
    }

    @Override
    public void insertTransiction(Transaction transaction) {
        try {
            Connection connection = connectionSingleton.getConnection();
            String query = "INSERT INTO usertransactionList VALUES(? , ? , ? , ? , ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1 , transaction.getUserDate());
            preparedStatement.setString(2 ,transaction.getUserAmount());
            preparedStatement.setString(3 , transaction.getUserType());
            preparedStatement.setString(4 , transaction.getUserEmail());
            preparedStatement.setString(5 , transaction.getUserCheck());
            preparedStatement.executeUpdate();
        }catch (SQLException ex ){
            ex.printStackTrace();
            System.out.println("Problem in userService");
        }
    }

    @Override
    public List<Transaction> getTransactions() {
        List<Transaction> transactions = new ArrayList<>();
        try{
            Connection connection = connectionSingleton.getConnection();
            String query = "SELECT * FROM usertransactionList";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Transaction tmp = new Transaction( resultSet.getString(1) , resultSet.getString(2) , resultSet.getString(3) , resultSet.getString(4) , resultSet.getString(5) );
                transactions.add(tmp);
            }
        }catch ( Exception e ){
            e.printStackTrace();
            System.out.println("Problem in userService");
        }
        return transactions;
    }

    @Override
    public void update(User user) {
        try {
            Connection connection = connectionSingleton.getConnection();
            String query = "UPDATE userdetails SET userName = ? , userNumber = ? , userAddress = ? , userBirthday = ? WHERE userEmail = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1 , user.getUserName());
            preparedStatement.setString(2 , user.getUserNumber());
            preparedStatement.setString(3 , user.getUserAddress());
            preparedStatement.setString(4 , user.getUserBirthday());
            preparedStatement.setString(5 , user.getUserEmail());
            preparedStatement.executeUpdate();
        }catch (SQLException ex ){
            ex.printStackTrace();
            System.out.println("Problem in userService");
        }
    }

    @Override
    public void insertCourier(Courier courier) {
        try {
            Connection connection = connectionSingleton.getConnection();
            String query = "INSERT INTO courierdata VALUES(? , ? , ? , ? , ? , ? , ? , ? , ? , ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1 , courier.getTracking());
            preparedStatement.setString(2, courier.getReceiverName());
            preparedStatement.setString(3, courier.getReceiverNumber());
            preparedStatement.setString(4, courier.getPickupZone());
            preparedStatement.setString(5, courier.getReceiverAdsress());
            preparedStatement.setInt(6, courier.getWeight());
            preparedStatement.setString( 7 , courier.getStatus());
            preparedStatement.setInt(8 , courier.getCheck());
            preparedStatement.setString(9 , courier.getReceiverEmail());
            preparedStatement.setString(10 , courier.getCollectAmount());
            preparedStatement.executeUpdate();
        }catch (SQLException ex ){
            ex.printStackTrace();
            System.out.println("Problem in userService");
        }
    }

    @Override
    public List<Courier> getCourierList() {
        List<Courier> courierList = new ArrayList<>();
        try{
            Connection connection = connectionSingleton.getConnection();
            String query = "SELECT * FROM courierdata";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Courier courier = new Courier(resultSet.getInt(1) , resultSet.getString(2) , resultSet.getString(3) , resultSet.getString(4) , resultSet.getString(5) , resultSet.getInt(6) , resultSet.getString(7) , resultSet.getInt(8) , resultSet.getString(9) , resultSet.getString(10));
                courierList.add(courier);
            }
        }catch (Exception ex ){
            ex.printStackTrace();
        }
        return courierList;
    }

    @Override
    public List<User> getUserList() {
        List<User> userList = new ArrayList<>();
        try{
            Connection connection = connectionSingleton.getConnection();
            String query = "SELECT * FROM userdetails";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                User tmp = new User(resultSet.getString(1) , resultSet.getString(2) , resultSet.getString(3) , resultSet.getString(4) , resultSet.getString(5));
                userList.add(tmp);
            }
        }catch (Exception ex ){
            ex.printStackTrace();
        }
        return userList;
    }
}
