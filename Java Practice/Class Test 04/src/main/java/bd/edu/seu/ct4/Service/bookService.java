package bd.edu.seu.ct4.Service;

import bd.edu.seu.ct4.Model.Book;
import bd.edu.seu.ct4.Util.connectionSingleton;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class bookService {

    public void insert(Book book ){
        try{
            Connection connection = connectionSingleton.getConnection();
            Statement statement = connection.createStatement();
            String query = "INSERT INTO bookinfo VALUES( '"+ book.getTitle()+"' , '" + book.getPrice()+ "', '" + book.getQuantity() + "' )";
            statement.executeUpdate(query);
        }catch (Exception ex){
            ex.printStackTrace();
        }
    }

    public void update (Book book ){
        try{
            Connection connection = connectionSingleton.getConnection();
            Statement statement = connection.createStatement();
            String query = "UPDATE bookinfo SET title = '" + book.getTitle() + "', price = " + book.getPrice() + " WHERE quantity = " + book.getQuantity();
            statement.executeUpdate(query);
        }catch (Exception ex){
            ex.printStackTrace();
        }
    }

    public void delete (Book book ){
        try{
            Connection connection = connectionSingleton.getConnection();
            Statement statement = connection.createStatement();
            String query = "DELETE FROM bookinfo WHERE quantity=" + book.getQuantity();
            statement.executeUpdate(query);
        }catch (Exception ex){
            ex.printStackTrace();
        }
    }

    public List<Book> getAll (){
        List<Book> allBook = new ArrayList<>();
        try{
            Connection connection = connectionSingleton.getConnection();
            Statement statement = connection.createStatement();
            String query = "SELECT * FROM bookinfo";
            ResultSet resultSet = statement.executeQuery(query);
            while(resultSet.next()){
                Book tmpBook = new Book();
                tmpBook.setTitle(resultSet.getString("title"));
                tmpBook.setPrice(resultSet.getDouble("price"));
                tmpBook.setQuantity(resultSet.getInt("quantity"));
                allBook.add(tmpBook);
            }

        }catch (Exception ex){
            ex.printStackTrace();
        }
        return allBook;
    }
}
