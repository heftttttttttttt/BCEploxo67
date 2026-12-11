package com.example.bceploxo67.service;

import com.example.bceploxo67.model.UserModel;
import com.example.bceploxo67.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public List<UserModel> findAll() {
        return userRepository.findAll();
    }

    @Override
    public List<UserModel> findAll(int page, int size, Map<String, String> filters) {
        return userRepository.findAll().stream()
                .filter(u -> filters.get("id") == null ||
                        u.getId().toString().equals(filters.get("id")))
                .filter(u -> filters.get("username") == null ||
                        u.getUsername().toLowerCase()
                                .contains(filters.get("username").toLowerCase()))
                .filter(u -> filters.get("lastName") == null ||
                        u.getLastName().toLowerCase()
                                .contains(filters.get("lastName").toLowerCase()))
                .filter(u -> filters.get("status") == null ||
                        u.getStatus().equals(filters.get("status")))
                .skip((long) page * size)
                .limit(size)
                .collect(Collectors.toList());
    }

    @Override
    public int count(Map<String, String> filters) {
        return (int) userRepository.findAll().stream()
                .filter(u -> filters.get("id") == null ||
                        u.getId().toString().equals(filters.get("id")))
                .filter(u -> filters.get("username") == null ||
                        u.getUsername().toLowerCase()
                                .contains(filters.get("username").toLowerCase()))
                .filter(u -> filters.get("lastName") == null ||
                        u.getLastName().toLowerCase()
                                .contains(filters.get("lastName").toLowerCase()))
                .filter(u -> filters.get("status") == null ||
                        u.getStatus().equals(filters.get("status")))
                .count();
    }

    @Override
    public UserModel findById(int id) {
        return userRepository.findById(id).orElse(null);
    }

    @Override
    public UserModel findByUsername(String username) {
        return userRepository.findByUsername(username).orElse(null);
    }

    @Override
    public List<UserModel> findByField(String field, Object value) {
        switch (field) {
            case "lastName":
                return userRepository.findByLastNameContainingIgnoreCase(value.toString());
            case "status":
                return userRepository.findByStatus(value.toString());
            case "idRole":
                return userRepository.findByIdRole((Integer) value);
            default:
                return List.of();
        }
    }

    @Override
    public UserModel add(UserModel user) {
        return userRepository.save(user);
    }

    @Override
    public UserModel update(UserModel user) {
        return userRepository.save(user);
    }

    @Override
    public void delete(int id) {
        userRepository.deleteById(id);
    }
}