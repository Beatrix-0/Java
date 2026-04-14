package bd.edu.seu.sampleproject.service;

import bd.edu.seu.sampleproject.Interface.studentInterface;
import bd.edu.seu.sampleproject.Model.Student;
import bd.edu.seu.sampleproject.util.connectionSingleton;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class studentService implements studentInterface {
    @Override
    public void insert(Student student) {
        try{
            Connection connection = connectionSingleton.getConnection();
            Statement statement = connection.createStatement();
            String query = "INSERT INTO studentinfo ( '" + student.getId() + "' , '" + student.getName() +"' , '" + student.getGrade() + "' )";
            statement.executeUpdate(query);
        }catch (Exception ex ){
            ex.printStackTrace();
        }
    }

    @Override
    public void update(Student student) {
        try{
            Connection connection = connectionSingleton.getConnection();
            Statement statement = connection.createStatement();
            String query =  "UPDATE studentinfo SET ID ='" + student.getId()+ "', Name = '" + student.getName()+ "' , WHERE CGPA =" + student.getGrade();
            statement.executeUpdate(query);
        }catch (Exception ex ){
            ex.printStackTrace();
        }
    }

    @Override
    public void delete(Student student) {
        try{
            Connection connection = connectionSingleton.getConnection();
            Statement statement = connection.createStatement();
            String query =  "DELETE FROM studentinfo WHERE =" + student.getGrade();
            statement.executeUpdate(query);
        }catch (Exception ex ){
            ex.printStackTrace();
        }
    }

    @Override
    public List<Student> getAll() {
        List<Student> studentData = new ArrayList<>();
        try{
            Connection connection = connectionSingleton.getConnection();
            Statement statement = connection.createStatement();
            String query =  "SELECT FROM studentinfo";
            ResultSet resultSet = statement.executeQuery(query);
            while(resultSet.next()){
                Student tmpStudent = new Student();
                tmpStudent.setId(resultSet.getInt("ID"));
                tmpStudent.setName(resultSet.getString("Name"));
                tmpStudent.setGrade(resultSet.getDouble("CGPA"));
                studentData.add(tmpStudent);
            }
        }catch (Exception ex ){
            ex.printStackTrace();
        }
        return studentData;
    }
}
