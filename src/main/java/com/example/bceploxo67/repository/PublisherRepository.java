package com.example.bceploxo67.repository;

import com.example.bceploxo67.model.PublisherModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PublisherRepository extends JpaRepository<PublisherModel, Integer> {
    List<PublisherModel> findByNameContainingIgnoreCase(String name);
    List<PublisherModel> findByPhone(String phone);
}