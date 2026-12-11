package com.example.bceploxo67.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "book_copy")
public class BookCopyModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_copy")
    private Integer id;

    @NotNull(message = "Укажите книгу")
    @ManyToOne
    @JoinColumn(name = "id_book", nullable = false)
    private BookModel book;

    @NotBlank(message = "Укажите статус")
    @Pattern(regexp = "Выдана|В наличии",
            message = "Статус: 'Выдана' или 'В наличии'")
    @Column(nullable = false, length = 20)
    private String status;

    @NotBlank(message = "Укажите местоположение")
    @Size(max = 20)
    @Column(nullable = false, length = 20)
    private String location;

    public BookCopyModel() { }

    public BookCopyModel(Integer id, BookModel book, String status, String location) {
        this.id = id;
        this.book = book;
        this.status = status;
        this.location = location;
    }

    public Integer getId() { return id; }
    public BookModel getBook() { return book; }
    public String getStatus() { return status; }
    public String getLocation() { return location; }

    public void setId(Integer id) { this.id = id; }
    public void setBook(BookModel book) { this.book = book; }
    public void setStatus(String status) { this.status = status; }
    public void setLocation(String location) { this.location = location; }
}