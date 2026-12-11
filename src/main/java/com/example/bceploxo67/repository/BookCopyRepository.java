package com.example.bceploxo67.repository;

import com.example.bceploxo67.model.BookCopyModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookCopyRepository extends JpaRepository<BookCopyModel, Integer> {
    List<BookCopyModel> findByBookId(int bookId);
    List<BookCopyModel> findByStatus(String status);
}