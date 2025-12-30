package com.example.assignment3;

public class Book {

    public String id;
    public String title;
    public String author;
    public String isbn;
    public String year;
    public Book() {}


    public Book(String title, String author, String isbn, String year) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.year = year;
    }
}