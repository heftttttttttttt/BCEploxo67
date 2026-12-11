package com.example.bceploxo67.repository;

import com.example.bceploxo67.model.FineModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FineRepository extends JpaRepository<FineModel, Integer> {
    List<FineModel> findByLoanId(int loanId);
    List<FineModel> findByPaid(boolean paid);
}