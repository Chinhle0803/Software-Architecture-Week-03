package com.library.model;

public abstract class Book {
    public String title;
    public String author;
    public String category;

    public Book(String title, String author, String category) {
        this.title = title;
        this.author = author;
        this.category = category;
    }

    @Override
    public String toString() {
        return "[" + this.getClass().getSimpleName() + "] "
                + title + " - " + author + " (" + category + ")";
    }
}
