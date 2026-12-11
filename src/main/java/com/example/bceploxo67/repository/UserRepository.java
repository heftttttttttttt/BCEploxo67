package com.example.bceploxo67.repository;

import com.example.bceploxo67.model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserModel, Integer> {
    Optional<UserModel> findByUsername(String username);
    List<UserModel> findByLastNameContainingIgnoreCase(String lastName);
    List<UserModel> findByStatus(String status);
    List<UserModel> findByIdRole(Integer idRole);
}