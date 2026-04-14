package bd.edu.seu.sampleproject.Interface;

import bd.edu.seu.sampleproject.Model.Student;

import java.util.List;

public interface studentInterface {
    void insert(Student student);
    void update(Student student);
    void delete(Student student);
    List<Student> getAll();
}
