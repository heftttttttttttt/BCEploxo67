package com.example.bceploxo67.service;

import com.example.bceploxo67.model.PublisherModel;
import com.example.bceploxo67.repository.PublisherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class PublisherServiceImpl implements PublisherService {

    @Autowired
    private PublisherRepository publisherRepository;

    @Override
    public List<PublisherModel> findAll() {
        return publisherRepository.findAll();
    }

    @Override
    public List<PublisherModel> findAll(int page, int size, Map<String, String> filters) {
        return publisherRepository.findAll().stream()
                .filter(p -> filters.get("id") == null ||
                        p.getId().toString().equals(filters.get("id")))
                .filter(p -> filters.get("name") == null ||
                        p.getName().toLowerCase()
                                .contains(filters.get("name").toLowerCase()))
                .skip((long) page * size)
                .limit(size)
                .collect(Collectors.toList());
    }

    @Override
    public int count(Map<String, String> filters) {
        return (int) publisherRepository.findAll().stream()
                .filter(p -> filters.get("id") == null ||
                        p.getId().toString().equals(filters.get("id")))
                .filter(p -> filters.get("name") == null ||
                        p.getName().toLowerCase()
                                .contains(filters.get("name").toLowerCase()))
                .count();
    }

    @Override
    public PublisherModel findById(int id) {
        return publisherRepository.findById(id).orElse(null);
    }

    @Override
    public List<PublisherModel> findByField(String field, Object value) {
        if ("name".equals(field)) {
            return publisherRepository.findByNameContainingIgnoreCase(value.toString());
        }
        return List.of();
    }

    @Override
    public PublisherModel add(PublisherModel publisher) {
        return publisherRepository.save(publisher);
    }

    @Override
    public PublisherModel update(PublisherModel publisher) {
        return publisherRepository.save(publisher);
    }

    @Override
    public void delete(int id) {
        publisherRepository.deleteById(id);
    }
}