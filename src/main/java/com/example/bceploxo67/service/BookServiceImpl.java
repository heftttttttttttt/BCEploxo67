package com.example.bceploxo67.service;

import com.example.bceploxo67.model.BookModel;
import com.example.bceploxo67.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private BookRepository bookRepository;

    @Override
    public List<BookModel> findAll() {
        return bookRepository.findAll();
    }

    @Override
    public List<BookModel> findAll(int page, int size, Map<String, String> filters) {
        return bookRepository.findAll().stream()
                .filter(b -> filters.get("id") == null ||
                        b.getId().toString().equals(filters.get("id")))
                .filter(b -> filters.get("title") == null ||
                        b.getTitle().toLowerCase()
                                .contains(filters.get("title").toLowerCase()))
                .filter(b -> filters.get("authorId") == null ||
                        b.getAuthor().getId().toString().equals(filters.get("authorId")))
                .skip((long) page * size)
                .limit(size)
                .collect(Collectors.toList());
    }

    @Override
    public int count(Map<String, String> filters) {
        return (int) bookRepository.findAll().stream()
                .filter(b -> filters.get("id") == null ||
                        b.getId().toString().equals(filters.get("id")))
                .filter(b -> filters.get("title") == null ||
                        b.getTitle().toLowerCase()
                                .contains(filters.get("title").toLowerCase()))
                .filter(b -> filters.get("authorId") == null ||
                        b.getAuthor().getId().toString().equals(filters.get("authorId")))
                .count();
    }

    @Override
    public BookModel findById(int id) {
        return bookRepository.findById(id).orElse(null);
    }

    @Override
    public List<BookModel> findByField(String field, Object value) {
        switch (field) {
            case "title":
                return bookRepository.findByTitleContainingIgnoreCase(value.toString());
            case "authorId":
                return bookRepository.findByAuthorId((int) value);
            case "genreId":
                return bookRepository.findByGenreId((int) value);
            case "publisherId":
                return bookRepository.findByPublisherId((int) value);
            default:
                return List.of();
        }
    }

    @Override
    public BookModel add(BookModel book) {
        return bookRepository.save(book);
    }

    @Override
    public BookModel update(BookModel book) {
        return bookRepository.save(book);
    }

    @Override
    public void delete(int id) {
        bookRepository.deleteById(id);
    }
}