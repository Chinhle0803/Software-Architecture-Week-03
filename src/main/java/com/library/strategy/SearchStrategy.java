package com.library.strategy;

import com.library.model.Book;
import java.util.List;

public interface SearchStrategy {
    void search(List<Book> books, String keyword);
}
