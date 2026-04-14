package com.example.book.services;

import com.example.book.interfaces.BookInterface;
import com.example.book.model.Book;
import com.example.book.utily.ConnectionSingleton;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookService implements BookInterface {
    @Override
    public void insert(Book book) {
        try{
            Connection connection= ConnectionSingleton.getConnection();
            String query ="INSERT INTO Book(Bookname,Authorname,price)VALUES(?,?,?)";
            PreparedStatement ps=connection.prepareStatement(query);
            ps.setString(1, book.getBookname());
            ps.setString(2,book.getAuthorname());
            ps.setDouble(3,book.getPrice());
            ps.executeUpdate();

        }catch(SQLException e){
            e.printStackTrace();
            System.out.println("failed to database connection");
        }

    }

    @Override
    public void update(Book book) {
       try {
           Connection connection=ConnectionSingleton.getConnection();
           String query="Update Book SET Authorname=?,price=?WHERE Bookname=?";
           PreparedStatement ps=connection.prepareStatement(query);
           ps.setString(1, book.getAuthorname());
           ps.setDouble(2, book.getPrice());
           ps.setString(3,book.getBookname());
           ps.executeUpdate();
       }catch (SQLException e){
           e.printStackTrace();
           System.out.println("failed to connect database");
       }
    }

    @Override
    public void delete(String Bookname) {
        try {
            Connection connection=ConnectionSingleton.getConnection();
            String query=" DELETE FROM Book WHERE Bookname=?";
            PreparedStatement ps=connection.prepareStatement(query);
            ps.setString(1,Bookname);
            ps.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
            System.out.println("failed to connet database");
        }

    }

    @Override
    public List<Book> getAll() {
        List<Book>books=new ArrayList<>();
        try {
            Connection connection=ConnectionSingleton.getConnection();
            String query="SELECT * FROM Book";
            PreparedStatement ps=connection.prepareStatement(query);
            ResultSet resultSet=ps.executeQuery();
            while(resultSet.next()) {
                Book book=new Book();
                book.setBookname(resultSet.getString("Bookname"));
                book.setAuthorname(resultSet.getString("Authorname"));
                book.setPrice(resultSet.getDouble("price"));
                books.add(book);
            }


        }catch(SQLException e){
            e.printStackTrace();
            System.out.println("failed to connect  database");
        }
        return  books;
    }

    @Override
   public Book get(String Bookname) {
        try {
            Connection connection=ConnectionSingleton.getConnection();
            String query="SELECT * FROM Book WHERE Bookname=?";
            PreparedStatement ps= connection.prepareStatement(query);
            ps.setString(1,Bookname);
            ResultSet resultSet=ps.executeQuery();
            if (resultSet.next()){
                Book book=new Book();
                book.setBookname(resultSet.getString("Bookname"));
                book.setAuthorname(resultSet.getString("Authorname"));
                book.setPrice(resultSet.getDouble("price"));
               return  book;

            }
        }catch (SQLException e){
            e.printStackTrace();
            System.out.println("failed to connect database");
        }
        return  null;
    }
}
