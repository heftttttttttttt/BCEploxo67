package com.example.bceploxo67.service;

import com.example.bceploxo67.model.UserModel;
import java.util.List;
import java.util.Map;

public interface UserService {
    List<UserModel> findAll();
    List<UserModel> findAll(int page, int size, Map<String, String> filters);
    int count(Map<String, String> filters);
    UserModel findById(int id);
    UserModel findByUsername(String username);
    List<UserModel> findByField(String field, Object value);
    UserModel add(UserModel user);
    UserModel update(UserModel user);
    void delete(int id);
}