package com.library.singleton;

import java.util.ArrayList;
import java.util.List;

import com.library.model.Book;
import com.library.observer.NotificationService;
import com.library.strategy.SearchStrategy;

public class LibraryManager {

    private static LibraryManager instance;

    private List<Book> books = new ArrayList<>();
    private NotificationService notificationService = new NotificationService();

    private LibraryManager() {}

    public static LibraryManager getInstance() {
        if (instance == null) {
            instance = new LibraryManager();
        }
        return instance;
    }

    public void addBook(Book book) {
        books.add(book);
        notificationService.notifyObservers("Có sách mới: " + book.title);
    }

    public void showBooks() {
        for (Book b : books) {
            System.out.println("- " + b);
        }
    }

    public void searchBook(SearchStrategy strategy, String keyword) {
        strategy.search(books, keyword);
    }

    public NotificationService getNotificationService() {
        return notificationService;
    }
}
