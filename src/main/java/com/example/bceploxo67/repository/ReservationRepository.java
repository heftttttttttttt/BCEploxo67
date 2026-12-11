package com.example.bceploxo67.repository;

import com.example.bceploxo67.model.ReservationModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<ReservationModel, Integer> {
    List<ReservationModel> findByUserId(int userId);
    List<ReservationModel> findByBookId(int bookId);
    List<ReservationModel> findByStatus(String status);
}