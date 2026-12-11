package com.example.bceploxo67.service;

import com.example.bceploxo67.model.GenreModel;
import com.example.bceploxo67.repository.GenreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class GenreServiceImpl implements GenreService {

    @Autowired
    private GenreRepository genreRepository;

    @Override
    public List<GenreModel> findAll() {
        return genreRepository.findAll();
    }

    @Override
    public List<GenreModel> findAll(int page, int size, Map<String, String> filters) {
        return genreRepository.findAll().stream()
                .filter(g -> filters.get("id") == null ||
                        g.getId().toString().equals(filters.get("id")))
                .filter(g -> filters.get("name") == null ||
                        g.getName().toLowerCase()
                                .contains(filters.get("name").toLowerCase()))
                .skip((long) page * size)
                .limit(size)
                .collect(Collectors.toList());
    }

    @Override
    public int count(Map<String, String> filters) {
        return (int) genreRepository.findAll().stream()
                .filter(g -> filters.get("id") == null ||
                        g.getId().toString().equals(filters.get("id")))
                .filter(g -> filters.get("name") == null ||
                        g.getName().toLowerCase()
                                .contains(filters.get("name").toLowerCase()))
                .count();
    }

    @Override
    public GenreModel findById(int id) {
        return genreRepository.findById(id).orElse(null);
    }

    @Override
    public List<GenreModel> findByField(String field, Object value) {
        if ("name".equals(field)) {
            return genreRepository.findByNameContainingIgnoreCase(value.toString());
        }
        return List.of();
    }

    @Override
    public GenreModel add(GenreModel genre) {
        return genreRepository.save(genre);
    }

    @Override
    public GenreModel update(GenreModel genre) {
        return genreRepository.save(genre);
    }

    @Override
    public void delete(int id) {
        genreRepository.deleteById(id);
    }
}