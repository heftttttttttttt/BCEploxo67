package com.example.bceploxo67.service;

import com.example.bceploxo67.model.BookCopyModel;
import com.example.bceploxo67.repository.BookCopyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class BookCopyServiceImpl implements BookCopyService {

    @Autowired
    private BookCopyRepository bookCopyRepository;

    @Override
    public List<BookCopyModel> findAll() {
        return bookCopyRepository.findAll();
    }

    @Override
    public List<BookCopyModel> findAll(int page, int size, Map<String, String> filters) {
        return bookCopyRepository.findAll().stream()
                .filter(c -> filters.get("id") == null ||
                        c.getId().toString().equals(filters.get("id")))
                .filter(c -> filters.get("bookId") == null ||
                        c.getBook().getId().toString().equals(filters.get("bookId")))
                .filter(c -> filters.get("status") == null ||
                        c.getStatus().toLowerCase()
                                .contains(filters.get("status").toLowerCase()))
                .skip((long) page * size)
                .limit(size)
                .collect(Collectors.toList());
    }

    @Override
    public int count(Map<String, String> filters) {
        return (int) bookCopyRepository.findAll().stream()
                .filter(c -> filters.get("id") == null ||
                        c.getId().toString().equals(filters.get("id")))
                .filter(c -> filters.get("bookId") == null ||
                        c.getBook().getId().toString().equals(filters.get("bookId")))
                .filter(c -> filters.get("status") == null ||
                        c.getStatus().toLowerCase()
                                .contains(filters.get("status").toLowerCase()))
                .count();
    }

    @Override
    public BookCopyModel findById(int id) {
        return bookCopyRepository.findById(id).orElse(null);
    }

    @Override
    public List<BookCopyModel> findByField(String field, Object value) {
        switch (field) {
            case "bookId":
                return bookCopyRepository.findByBookId((int) value);
            case "status":
                return bookCopyRepository.findByStatus(value.toString());
            default:
                return List.of();
        }
    }

    @Override
    public BookCopyModel add(BookCopyModel copy) {
        return bookCopyRepository.save(copy);
    }

    @Override
    public BookCopyModel update(BookCopyModel copy) {
        return bookCopyRepository.save(copy);
    }

    @Override
    public void delete(int id) {
        bookCopyRepository.deleteById(id);
    }
}