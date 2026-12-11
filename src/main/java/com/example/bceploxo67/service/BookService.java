package com.example.bceploxo67.service;

import com.example.bceploxo67.model.BookModel;
import java.util.List;
import java.util.Map;

public interface BookService {
    List<BookModel> findAll();
    List<BookModel> findAll(int page, int size, Map<String, String> filters);
    int count(Map<String, String> filters);
    BookModel findById(int id);
    List<BookModel> findByField(String field, Object value);
    BookModel add(BookModel book);
    BookModel update(BookModel book);
    void delete(int id);
}