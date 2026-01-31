package com.library.strategy;

import com.library.model.Book;
import java.util.List;

public class AuthorSearch implements SearchStrategy {

    @Override
    public void search(List<Book> books, String keyword) {
        System.out.println("Tìm theo tác giả: " + keyword);

        books.stream()
                .filter(b -> b.author.toLowerCase().contains(keyword.toLowerCase()))
                .forEach(System.out::println);
    }
}
