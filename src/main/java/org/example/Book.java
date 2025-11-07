package org.example;

public class Book {

    private String title;
    private String author;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    public void printBook() {
        System.out.println(title + " by " + author);
    }
}
