package com.example.bceploxo67.repository;

import com.example.bceploxo67.model.BookModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<BookModel, Integer> {
    List<BookModel> findByTitleContainingIgnoreCase(String title);
    List<BookModel> findByAuthorId(int authorId);
    List<BookModel> findByGenreId(int genreId);
    List<BookModel> findByPublisherId(int publisherId);
}