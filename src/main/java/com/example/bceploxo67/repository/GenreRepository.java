package com.example.bceploxo67.repository;

import com.example.bceploxo67.model.GenreModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GenreRepository extends JpaRepository<GenreModel, Integer> {
    List<GenreModel> findByNameContainingIgnoreCase(String name);
}