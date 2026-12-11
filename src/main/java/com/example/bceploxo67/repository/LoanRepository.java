package com.example.bceploxo67.repository;

import com.example.bceploxo67.model.LoanModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LoanRepository extends JpaRepository<LoanModel, Integer> {
    List<LoanModel> findByUserId(int userId);
    List<LoanModel> findByCopyId(int copyId);
    List<LoanModel> findByStatus(String status);
}