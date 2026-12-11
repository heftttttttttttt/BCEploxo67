package com.example.bceploxo67.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
@Table(name = "loan")
public class LoanModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_loan")
    private Integer id;

    @NotNull(message = "Укажите пользователя")
    @ManyToOne
    @JoinColumn(name = "id_user", nullable = false)
    private UserModel user;

    @NotNull(message = "Укажите копию книги")
    @ManyToOne
    @JoinColumn(name = "id_copy", nullable = false)
    private BookCopyModel copy;

    @NotNull(message = "Дата выдачи обязательна")
    @PastOrPresent(message = "Дата выдачи не может быть в будущем")
    @Column(name = "loan_date", nullable = false)
    private LocalDate loanDate;

    @NotNull(message = "Срок возврата обязателен")
    @Future(message = "Срок возврата должен быть в будущем")
    @Column(name = "due_date", nullable = false)
    private LocalDate dueDate;

    @PastOrPresent
    @Column(name = "return_date")
    private LocalDate returnDate;

    @Pattern(regexp = "Активен|Завершён|Просрочено")
    @Column(length = 20)
    private String status;

    public LoanModel() { }

    public LoanModel(Integer id, UserModel user, BookCopyModel copy,
                     LocalDate loanDate, LocalDate dueDate,
                     LocalDate returnDate, String status) {
        this.id = id;
        this.user = user;
        this.copy = copy;
        this.loanDate = loanDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.status = status;
    }

    public Integer getId() { return id; }
    public UserModel getUser() { return user; }
    public BookCopyModel getCopy() { return copy; }
    public LocalDate getLoanDate() { return loanDate; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public String getStatus() { return status; }

    public void setId(Integer id) { this.id = id; }
    public void setUser(UserModel user) { this.user = user; }
    public void setCopy(BookCopyModel copy) { this.copy = copy; }
    public void setLoanDate(LocalDate loanDate) { this.loanDate = loanDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }
    public void setStatus(String status) { this.status = status; }
}