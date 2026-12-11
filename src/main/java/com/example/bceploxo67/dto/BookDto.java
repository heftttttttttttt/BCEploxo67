package com.example.bceploxo67.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "Книга")
public class BookDto {

    @Schema(description = "ID книги", example = "1")
    private Integer id;

    @NotBlank(message = "Название книги обязательно")
    @Size(max = 225)
    @Schema(description = "Название", example = "Война и мир")
    private String title;

    @NotNull(message = "Укажите ID автора")
    @Schema(description = "ID автора", example = "1")
    private Integer authorId;

    @NotNull(message = "Укажите ID жанра")
    @Schema(description = "ID жанра", example = "1")
    private Integer genreId;

    @NotNull(message = "Укажите ID издательства")
    @Schema(description = "ID издательства", example = "1")
    private Integer publisherId;

    @Positive(message = "Количество страниц > 0")
    @Schema(description = "Количество страниц", example = "1225")
    private Integer pageCount;

    @Min(value = 0, message = "Год не может быть отрицательным")
    @Max(value = 2100, message = "Год слишком большой")
    @Schema(description = "Год публикации", example = "1869")
    private Integer publicationYear;

    @Schema(description = "Описание")
    private String description;

    @Schema(description = "Ссылка на обложку", example = "/images/books/voinaimir.jpg")
    private String imageUrl;

    public BookDto() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public Integer getAuthorId() { return authorId; }
    public void setAuthorId(Integer authorId) { this.authorId = authorId; }
    public Integer getGenreId() { return genreId; }
    public void setGenreId(Integer genreId) { this.genreId = genreId; }
    public Integer getPublisherId() { return publisherId; }
    public void setPublisherId(Integer publisherId) { this.publisherId = publisherId; }
    public Integer getPageCount() { return pageCount; }
    public void setPageCount(Integer pageCount) { this.pageCount = pageCount; }
    public Integer getPublicationYear() { return publicationYear; }
    public void setPublicationYear(Integer publicationYear) { this.publicationYear = publicationYear; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}