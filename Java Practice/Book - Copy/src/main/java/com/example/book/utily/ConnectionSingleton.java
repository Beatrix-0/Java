package com.example.book.utily;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionSingleton {
    private  static  final String DB_HOST="localhost";
    private static  final String DB_PORT="3306";
    private static  final String DB_USER="root";
    private static  final String DB_PASSWORD="shihab285";
    private static  final String DB_NAME="book";
    private static  final  String DB_URL="jdbc:mysql://"+DB_HOST+":"+DB_PORT+"/"+DB_NAME;
    private static java.sql.Connection connection;
    private static  ConnectionSingleton instance=new ConnectionSingleton();
    private ConnectionSingleton(){
        try {
            connection=DriverManager.getConnection(DB_URL,DB_USER,DB_PASSWORD);
            System.out.println("dtabase connection succesfully");

        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Connection failed to database");
        }
    }
public static Connection getConnection(){
        return connection;
}
}
