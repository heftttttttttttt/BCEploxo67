package com.example.bceploxo67.service;

import com.example.bceploxo67.model.PublisherModel;
import java.util.List;
import java.util.Map;

public interface PublisherService {
    List<PublisherModel> findAll();
    List<PublisherModel> findAll(int page, int size, Map<String, String> filters);
    int count(Map<String, String> filters);
    PublisherModel findById(int id);
    List<PublisherModel> findByField(String field, Object value);
    PublisherModel add(PublisherModel publisher);
    PublisherModel update(PublisherModel publisher);
    void delete(int id);
}