package com.example.bceploxo67.service;

import com.example.bceploxo67.model.AuthorModel;
import com.example.bceploxo67.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AuthorServiceImpl implements AuthorService {

    @Autowired
    private AuthorRepository authorRepository;

    @Override
    public List<AuthorModel> findAll() {
        return authorRepository.findAll();
    }

    @Override
    public List<AuthorModel> findAll(int page, int size, Map<String, String> filters) {
        return authorRepository.findAll().stream()
                .filter(a -> filters.get("id") == null ||
                        a.getId().toString().equals(filters.get("id")))
                .filter(a -> filters.get("lastName") == null ||
                        a.getLastName().toLowerCase()
                                .contains(filters.get("lastName").toLowerCase()))
                .filter(a -> filters.get("firstName") == null ||
                        a.getFirstName().toLowerCase()
                                .contains(filters.get("firstName").toLowerCase()))
                .skip((long) page * size)
                .limit(size)
                .collect(Collectors.toList());
    }

    @Override
    public int count(Map<String, String> filters) {
        return (int) authorRepository.findAll().stream()
                .filter(a -> filters.get("id") == null ||
                        a.getId().toString().equals(filters.get("id")))
                .filter(a -> filters.get("lastName") == null ||
                        a.getLastName().toLowerCase()
                                .contains(filters.get("lastName").toLowerCase()))
                .filter(a -> filters.get("firstName") == null ||
                        a.getFirstName().toLowerCase()
                                .contains(filters.get("firstName").toLowerCase()))
                .count();
    }

    @Override
    public AuthorModel findById(int id) {
        return authorRepository.findById(id).orElse(null);
    }

    @Override
    public List<AuthorModel> findByField(String field, Object value) {
        switch (field) {
            case "lastName":
                return authorRepository.findByLastNameContainingIgnoreCase(value.toString());
            case "firstName":
                return authorRepository.findByFirstNameContainingIgnoreCase(value.toString());
            default:
                return List.of();
        }
    }

    @Override
    public AuthorModel add(AuthorModel author) {
        return authorRepository.save(author);
    }

    @Override
    public AuthorModel update(AuthorModel author) {
        return authorRepository.save(author);
    }

    @Override
    public void delete(int id) {
        authorRepository.deleteById(id);
    }
}