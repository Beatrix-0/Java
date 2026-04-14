package bd.edu.seu.sampleproject.Controller;

import bd.edu.seu.sampleproject.Model.Student;
import bd.edu.seu.sampleproject.service.studentService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class StudentController{

    @FXML
    private TableColumn<Student, Number> cgpaColumn;

    @FXML
    private TableColumn<Student, Number> idColumn;

    @FXML
    private TableColumn<Student, String> nameColumn;

    @FXML
    private TextField studentGpa;

    @FXML
    private TextField studentId;

    @FXML
    private TextField studentName;

    @FXML
    private TableView<Student> studentTableData;

    @FXML
    void Save(ActionEvent event) {
        int id = Integer.parseInt(studentId.getText());
        String name = studentName.getText();
        Double gpa = Double.parseDouble(studentGpa.getText());

        Student student = new Student(id, name, gpa);
        studentService sc = new studentService();
        sc.insert(student);
        sc.update(student);
        sc.delete(student);

    }

}
