package com.library;

import com.library.model.*;
import com.library.singleton.LibraryManager;
import com.library.strategy.*;
import com.library.decorator.*;
import com.library.observer.*;

public class Main {
    public static void main(String[] args) {

        System.out.println("===== LIBRARY MANAGEMENT SYSTEM =====\n");

        // Singleton Library Manager
        LibraryManager manager = LibraryManager.getInstance();

        // Observer: Librarian đăng ký nhận thông báo
        Librarian lib1 = new Librarian("Nhân viên A");
        Librarian lib2 = new Librarian("Nhân viên B");

        manager.getNotificationService().addObserver(lib1);
        manager.getNotificationService().addObserver(lib2);

        // Factory: Thêm sách mới
        Book b1 = BookFactory.createBook("paper",
                "Java Basics", "Nguyen Van A", "Programming");

        Book b2 = BookFactory.createBook("ebook",
                "Spring Boot Guide", "Tran Van B", "Backend");

        Book b3 = BookFactory.createBook("audio",
                "Clean Architecture", "Robert Martin", "Software");

        manager.addBook(b1);
        manager.addBook(b2);
        manager.addBook(b3);

        System.out.println("\n===== DANH SÁCH SÁCH TRONG THƯ VIỆN =====");
        manager.showBooks();

        // Strategy: Tìm kiếm sách
        System.out.println("\n===== SEARCH STRATEGY =====");
        SearchStrategy searchByName = new NameSearch();
        manager.searchBook(searchByName, "Java");

        SearchStrategy searchByAuthor = new AuthorSearch();
        manager.searchBook(searchByAuthor, "Robert");

        // Decorator: Mượn sách + Gia hạn + Bản đặc biệt
        System.out.println("\n===== BORROW DECORATOR =====");
        BorrowService borrow = new BasicBorrow();
        borrow = new RenewDecorator(borrow);
        borrow = new SpecialEditionDecorator(borrow);

        borrow.borrow();

        System.out.println("\n\n===== DONE =====");
    }
}
