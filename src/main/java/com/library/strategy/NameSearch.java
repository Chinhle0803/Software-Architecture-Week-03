package com.library.strategy;

import com.library.model.Book;
import java.util.List;

public class NameSearch implements SearchStrategy {

    @Override
    public void search(List<Book> books, String keyword) {
        System.out.println("Tìm theo tên: " + keyword);

        books.stream()
                .filter(b -> b.title.toLowerCase().contains(keyword.toLowerCase()))
                .forEach(System.out::println);
    }
}
