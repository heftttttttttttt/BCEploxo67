package com.example.bceploxo67.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

@Schema(description = "Бронь книги")
public class ReservationDto {

    @Schema(description = "ID брони", example = "1")
    private Integer id;

    @NotNull(message = "Укажите ID пользователя")
    @Schema(description = "ID пользователя", example = "1")
    private Integer userId;

    @NotNull(message = "Укажите ID книги")
    @Schema(description = "ID книги", example = "1")
    private Integer bookId;

    @NotNull(message = "Дата брони обязательна")
    @PastOrPresent
    @Schema(description = "Дата брони", example = "2026-01-01")
    private LocalDate reservationDate;

    @Pattern(regexp = "Активен|Выполнена|Отменена")
    @Schema(description = "Статус", example = "Активен")
    private String status;

    public ReservationDto() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
    public Integer getBookId() { return bookId; }
    public void setBookId(Integer bookId) { this.bookId = bookId; }
    public LocalDate getReservationDate() { return reservationDate; }
    public void setReservationDate(LocalDate reservationDate) { this.reservationDate = reservationDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}