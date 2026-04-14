package com.example.book.interfaces;

import com.example.book.model.Book;

import java.util.List;

public interface BookInterface {
    void  insert(Book book);
    void  update(Book book);
    void  delete(String Bookname);
    List<Book>getAll();
    Book get(String Bookname);

}
