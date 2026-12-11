package com.example.bceploxo67.service;

import com.example.bceploxo67.model.FineModel;
import java.util.List;
import java.util.Map;

public interface FineService {
    List<FineModel> findAll();
    List<FineModel> findAll(int page, int size, Map<String, String> filters);
    int count(Map<String, String> filters);
    FineModel findById(int id);
    List<FineModel> findByField(String field, Object value);
    FineModel add(FineModel fine);
    FineModel update(FineModel fine);
    void delete(int id);
}