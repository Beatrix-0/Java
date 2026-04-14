package com.example.book.model;

public class Book {
    String  Bookname;
    String Authorname;
    Double Price;

    public Book() {
    }

    public Book(String Bookname,String Authorname,double Price) {
        this.Authorname=Authorname;
          this.Bookname=Bookname;
           this.Price=Price;
}

    public String getBookname() {
        return Bookname;
    }

    public void setBookname(String bookname) {
        Bookname = bookname;
    }

    public String getAuthorname() {
        return Authorname;
    }

    public void setAuthorname(String authorname) {
        Authorname = authorname;
    }

    public Double getPrice() {
        return Price;
    }

    public void setPrice(Double Price) {
        this.Price = Price;
    }
}