package com.example.bceploxo67.service;

import com.example.bceploxo67.model.BookCopyModel;
import java.util.List;
import java.util.Map;

public interface BookCopyService {
    List<BookCopyModel> findAll();
    List<BookCopyModel> findAll(int page, int size, Map<String, String> filters);
    int count(Map<String, String> filters);
    BookCopyModel findById(int id);
    List<BookCopyModel> findByField(String field, Object value);
    BookCopyModel add(BookCopyModel copy);
    BookCopyModel update(BookCopyModel copy);
    void delete(int id);
}