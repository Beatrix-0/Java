package bd.edu.seu.practiceproject.Interface;

import bd.edu.seu.practiceproject.Model.Product;

import java.util.List;

public interface productInterface {
    void insert(Product product);
    void delete(Product product);
    void update (Product product);
    List<Product> getAll();
}
