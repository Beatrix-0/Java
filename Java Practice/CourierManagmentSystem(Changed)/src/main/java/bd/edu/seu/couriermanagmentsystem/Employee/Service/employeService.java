package bd.edu.seu.couriermanagmentsystem.Employee.Service;

import bd.edu.seu.couriermanagmentsystem.Employee.Interface.employeInterface;
import bd.edu.seu.couriermanagmentsystem.Employee.Model.Employe;
import bd.edu.seu.couriermanagmentsystem.utill.connectionSingleton;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class employeService implements employeInterface {

    @Override
    public void insert(Employe employe) {
        try{
            Connection connection = connectionSingleton.getConnection();
            String query = "INSERT INTO employeinfo VALUES ( ? , ? , ? , ? , ? , ? , ? , ? , ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1 , employe.getEmpName());
            preparedStatement.setString(2 , employe.getEmpBirth());
            preparedStatement.setString(3 , employe.getEmpEmail());
            preparedStatement.setString(4 , employe.getEmpPhone());
            preparedStatement.setString(5 , employe.getEmpZone());
            preparedStatement.setString(6 , employe.getEmpAddress());
            preparedStatement.setString(7 , employe.getEmpPassword());
            preparedStatement.setString(8 , employe.getEmpStatus());
            preparedStatement.setInt(9 , employe.getEmpcheck());
            preparedStatement.executeUpdate();
        }catch (Exception e){
            e.printStackTrace();
            System.out.println("Problem in employeService");
        }
    }

    @Override
    public List<Employe> getAll() {
       List<Employe> employeList = new ArrayList<>();
       try{
           Connection connection = connectionSingleton.getConnection();
           String query = "SELECT * FROM employeinfo";
           PreparedStatement preparedStatement = connection.prepareStatement(query);
           ResultSet resultSet = preparedStatement.executeQuery();
           while (resultSet.next()){
               Employe emp = new Employe(resultSet.getString(1) , resultSet.getString(2) ,  resultSet.getString(3) ,  resultSet.getString(4) ,  resultSet.getString(5) ,  resultSet.getString(6) ,  resultSet.getString(7) ,  resultSet.getString(8) ,  resultSet.getInt(9));
               employeList.add(emp);
           }
       }catch (Exception e){
           e.printStackTrace();
           System.out.println("Problem in employeService");
       }
       return employeList;
    }
}
