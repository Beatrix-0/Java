package bd.edu.seu.couriermanagmentsystem.Employee.Interface;

import bd.edu.seu.couriermanagmentsystem.Employee.Model.Employe;

import java.util.List;

public interface employeInterface {
    void insert(Employe employe);
    List<Employe> getAll();
}
