package bd.edu.seu.ct4.Interface;

import bd.edu.seu.ct4.Model.Book;

import java.util.List;

public interface bookInterface {
    void insert(Book book);
    void update(Book book);
    void delete(Book book);
    List<Book> getAll();
}
