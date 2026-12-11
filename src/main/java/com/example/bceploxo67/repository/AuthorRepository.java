package com.example.bceploxo67.repository;

import com.example.bceploxo67.model.AuthorModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuthorRepository extends JpaRepository<AuthorModel, Integer> {
    List<AuthorModel> findByLastNameContainingIgnoreCase(String lastName);
    List<AuthorModel> findByFirstNameContainingIgnoreCase(String firstName);
}