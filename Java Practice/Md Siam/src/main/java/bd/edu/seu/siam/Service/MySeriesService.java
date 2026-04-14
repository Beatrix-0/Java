package bd.edu.seu.siam.Service;

import bd.edu.seu.siam.Interface.MySeriesInterface;
import bd.edu.seu.siam.Model.MySeries;
import bd.edu.seu.siam.Utill.connectionSingleton;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MySeriesService implements MySeriesInterface {
    @Override
    public void save(MySeries mySeries) {
        try{
            Connection connection = connectionSingleton.getConnection();
            String query = "INSERT INTO seriesinfo VALUES(?,?,?,?)";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, mySeries.getName());
            preparedStatement.setInt(2, mySeries.getSeason());
            preparedStatement.setInt(3, mySeries.getYear());
            preparedStatement.setDouble(4, mySeries.getRating());
            preparedStatement.executeUpdate();
        } catch (Exception ex ){
            ex.printStackTrace();
            System.out.println("MySeriesService");
        }
    }
}
