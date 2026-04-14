package bd.edu.seu.sampleproject.service;

import bd.edu.seu.sampleproject.Model.Product;
import bd.edu.seu.sampleproject.util.connectionSingleton;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class productService {
    public void insert( Product product) {
        try{
            Connection connection = connectionSingleton.getConnection();
            Statement statement = connection.createStatement();
            String query = "INSERT INTO productinfo VALUES('" + product.getId() + "', '" + product.getName() + "', '" + product.getPrice() + "')";
            statement.executeUpdate(query);
        }catch(Exception ex){
            ex.printStackTrace();
            System.out.println("Database Problem (productService)");
        }
    }

    public void update( Product product) {
        try{
            Connection connection = connectionSingleton.getConnection();
            Statement statement = connection.createStatement();
            String query = "UPDATE productinfo SET Name='" + product.getName() + "', Price='" + product.getPrice() + "' WHERE ID='" + product.getId();
            statement.executeUpdate(query);
        }catch(Exception ex){
            ex.printStackTrace();
            System.out.println("Database Problem (productService)");
        }
    }

    public void delete( Product product) {
        try{
            Connection connection = connectionSingleton.getConnection();
            Statement statement = connection.createStatement();
            String query = "DELETE FROM productinfo WHERE ID=" + product.getId();
            statement.executeUpdate(query);
        }catch(Exception ex){
            ex.printStackTrace();
            System.out.println("Database Problem (productService)");
        }
    }

    public List<Product> list() {
        List<Product> products = new ArrayList<>();
        try {
            Connection connection = connectionSingleton.getConnection();
            Statement statement = connection.createStatement();
            String query = "SELECT * FROM productinfo";
            ResultSet resultSet = statement.executeQuery(query);
            while (resultSet.next()) {
                Product product = new Product();
                product.setId(resultSet.getInt("id"));// db values name
                product.setName(resultSet.getString("name"));
                product.setPrice(resultSet.getDouble("price"));
                products.add(product);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            System.out.println("Database Problem (productService)");
        }
        return products;
    }

}
