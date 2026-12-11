package com.example.bceploxo67.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "book")
public class BookModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_book")
    private Integer id;

    @NotBlank(message = "Название книги обязательно")
    @Size(max = 225)
    @Column(nullable = false, length = 225)
    private String title;

    @ManyToOne
    @JoinColumn(name = "id_author", nullable = false)
    @NotNull(message = "Укажите автора")
    private AuthorModel author;

    @ManyToOne
    @JoinColumn(name = "id_genre", nullable = false)
    @NotNull(message = "Укажите жанр")
    private GenreModel genre;

    @ManyToOne
    @JoinColumn(name = "id_publisher", nullable = false)
    @NotNull(message = "Укажите издательство")
    private PublisherModel publisher;

    @Positive(message = "Количество страниц > 0")
    @Column(name = "page_count", nullable = false)
    private Integer pageCount;

    @Min(value = 0, message = "Год не может быть отрицательным")
    @Max(value = 2100, message = "Год слишком большой")
    @Column(name = "publication_year", nullable = false)
    private Integer publicationYear;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "image_url", length = 500)
    private String imageUrl;

    public BookModel() { }

    public BookModel(Integer id, String title, AuthorModel author,
                     GenreModel genre, PublisherModel publisher,
                     Integer pageCount, Integer publicationYear,
                     String description) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.publisher = publisher;
        this.pageCount = pageCount;
        this.publicationYear = publicationYear;
        this.description = description;
    }

    public Integer getId() { return id; }
    public String getTitle() { return title; }
    public AuthorModel getAuthor() { return author; }
    public GenreModel getGenre() { return genre; }
    public PublisherModel getPublisher() { return publisher; }
    public Integer getPageCount() { return pageCount; }
    public Integer getPublicationYear() { return publicationYear; }
    public String getDescription() { return description; }
    public String getImageUrl() { return imageUrl; }

    public void setId(Integer id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setAuthor(AuthorModel author) { this.author = author; }
    public void setGenre(GenreModel genre) { this.genre = genre; }
    public void setPublisher(PublisherModel publisher) { this.publisher = publisher; }
    public void setPageCount(Integer pageCount) { this.pageCount = pageCount; }
    public void setPublicationYear(Integer publicationYear) { this.publicationYear = publicationYear; }
    public void setDescription(String description) { this.description = description; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}