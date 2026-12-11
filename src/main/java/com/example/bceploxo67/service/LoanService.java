package com.example.bceploxo67.service;

import com.example.bceploxo67.model.LoanModel;
import java.util.List;
import java.util.Map;

public interface LoanService {
    List<LoanModel> findAll();
    List<LoanModel> findAll(int page, int size, Map<String, String> filters);
    int count(Map<String, String> filters);
    LoanModel findById(int id);
    List<LoanModel> findByField(String field, Object value);
    LoanModel add(LoanModel loan);
    LoanModel update(LoanModel loan);
    void delete(int id);
}