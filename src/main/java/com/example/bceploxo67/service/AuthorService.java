package com.example.bceploxo67.service;

import com.example.bceploxo67.model.AuthorModel;
import java.util.List;
import java.util.Map;

public interface AuthorService {
    List<AuthorModel> findAll();
    List<AuthorModel> findAll(int page, int size, Map<String, String> filters);
    int count(Map<String, String> filters);
    AuthorModel findById(int id);
    List<AuthorModel> findByField(String field, Object value);
    AuthorModel add(AuthorModel author);
    AuthorModel update(AuthorModel author);
    void delete(int id);
}