package com.example.bceploxo67.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

@Schema(description = "Выдача книги")
public class LoanDto {

    @Schema(description = "ID выдачи", example = "1")
    private Integer id;

    @NotNull(message = "Укажите ID пользователя")
    @Schema(description = "ID пользователя", example = "1")
    private Integer userId;

    @NotNull(message = "Укажите ID копии")
    @Schema(description = "ID копии", example = "1")
    private Integer copyId;

    @NotNull(message = "Дата выдачи обязательна")
    @PastOrPresent
    @Schema(description = "Дата выдачи", example = "2026-01-01")
    private LocalDate loanDate;

    @NotNull(message = "Срок возврата обязателен")
    @Future
    @Schema(description = "Срок возврата", example = "2026-02-01")
    private LocalDate dueDate;

    @PastOrPresent
    @Schema(description = "Дата возврата", example = "2026-01-15")
    private LocalDate returnDate;

    @Pattern(regexp = "Активен|Завершён|Просрочено")
    @Schema(description = "Статус", example = "Активен")
    private String status;

    public LoanDto() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
    public Integer getCopyId() { return copyId; }
    public void setCopyId(Integer copyId) { this.copyId = copyId; }
    public LocalDate getLoanDate() { return loanDate; }
    public void setLoanDate(LocalDate loanDate) { this.loanDate = loanDate; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}