package com.library.model;

public class BookFactory {
    public static Book createBook(String type, String title, String author, String category) {

        if (type == null) return null;

        switch (type.toLowerCase()) {
            case "paper":
                return new PaperBook(title, author, category);
            case "ebook":
                return new EBook(title, author, category);
            case "audio":
                return new AudioBook(title, author, category);
            default:
                return null;
        }
    }
}
