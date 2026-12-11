package com.example.bceploxo67.service;

import com.example.bceploxo67.model.GenreModel;
import java.util.List;
import java.util.Map;

public interface GenreService {
    List<GenreModel> findAll();
    List<GenreModel> findAll(int page, int size, Map<String, String> filters);
    int count(Map<String, String> filters);
    GenreModel findById(int id);
    List<GenreModel> findByField(String field, Object value);
    GenreModel add(GenreModel genre);
    GenreModel update(GenreModel genre);
    void delete(int id);
}