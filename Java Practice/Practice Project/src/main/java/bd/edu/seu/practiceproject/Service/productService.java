package bd.edu.seu.practiceproject.Service;

import bd.edu.seu.practiceproject.Interface.productInterface;
import bd.edu.seu.practiceproject.Model.Product;
import bd.edu.seu.practiceproject.Utill.connectionSingleton;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class productService implements productInterface {
    @Override
    public void insert(Product product) {
        try{
            Connection connection = connectionSingleton.getConnection();
            String query = "INSERT INTO product VALUES(?,?,?,?)";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, product.getChoice());
            preparedStatement.setString(2, product.getBirthday());
            preparedStatement.setInt(3, product.getQuantity());
            preparedStatement.setDouble(4, product.getPrice());
            preparedStatement.executeUpdate();
        }catch (Exception ex ){
            ex.printStackTrace();
        }
    }

    @Override
    public void update(Product product) {
        try{
            Connection connection = connectionSingleton.getConnection();
            String query = "UPDATE product SET choice = ? , birthday = ? , quantity = ? , price = ? WHERE choice = ? and price = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, product.getChoice());
            preparedStatement.setString(2, product.getBirthday());
            preparedStatement.setInt(3, product.getQuantity());
            preparedStatement.setDouble(4, product.getPrice());
            preparedStatement.setString(5, product.getChoice());
            preparedStatement.setDouble(6, product.getPrice());
            preparedStatement.executeUpdate();
        }catch (Exception ex ){
            ex.printStackTrace();
        }
    }

    @Override
    public void delete(Product product) {
        try{
            Connection connection = connectionSingleton.getConnection();
            String query = "DELETE FROM product WHERE price = ? AND choice = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setDouble(1, product.getPrice());
            preparedStatement.setString(2, product.getChoice());
            preparedStatement.executeUpdate();
        }catch (Exception ex ){
            ex.printStackTrace();
        }
    }

    @Override
    public List<Product> getAll() {
       List<Product> producList = new ArrayList<>();
        try{
            Connection connection = connectionSingleton.getConnection();
            String query = "SELECT * FROM productinfo";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();
            while ( resultSet.next()){
                Product tmp = new Product(resultSet.getString(1) , resultSet.getString(2) , resultSet.getInt(3) , resultSet.getDouble(4));
                producList.add(tmp);
            }
        }catch (Exception ex ){
            ex.printStackTrace();
        }
        return producList;
    }
}
