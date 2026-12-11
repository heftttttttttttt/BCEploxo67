package com.example.bceploxo67.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Schema(description = "Копия книги")
public class BookCopyDto {

    @Schema(description = "ID копии", example = "1")
    private Integer id;

    @NotNull(message = "Укажите ID книги")
    @Schema(description = "ID книги", example = "1")
    private Integer bookId;

    @NotBlank(message = "Укажите статус")
    @Pattern(regexp = "Выдана|В наличии", message = "Статус: 'Выдана' или 'В наличии'")
    @Schema(description = "Статус", example = "В наличии")
    private String status;

    @NotBlank(message = "Укажите местоположение")
    @Size(max = 20)
    @Schema(description = "Местоположение", example = "Стеллаж 1, полка 3")
    private String location;

    public BookCopyDto() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getBookId() { return bookId; }
    public void setBookId(Integer bookId) { this.bookId = bookId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
}