package com.library.strategy;

import com.library.model.Book;
import java.util.List;

public class CategorySearch implements SearchStrategy {

    @Override
    public void search(List<Book> books, String keyword) {
        System.out.println("Tìm theo thể loại: " + keyword);

        books.stream()
                .filter(b -> b.category.toLowerCase().contains(keyword.toLowerCase()))
                .forEach(System.out::println);
    }
}
