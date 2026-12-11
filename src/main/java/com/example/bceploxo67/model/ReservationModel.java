package com.example.bceploxo67.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
@Table(name = "reservation")
public class ReservationModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_reservation")
    private Integer id;

    @NotNull(message = "Укажите пользователя")
    @ManyToOne
    @JoinColumn(name = "id_user", nullable = false)
    private UserModel user;

    @NotNull(message = "Укажите книгу")
    @ManyToOne
    @JoinColumn(name = "id_book", nullable = false)
    private BookModel book;

    @NotNull(message = "Дата брони обязательна")
    @PastOrPresent(message = "Дата брони не может быть в будущем")
    @Column(name = "reservation_date", nullable = false)
    private LocalDate reservationDate;

    @Pattern(regexp = "Активен|Выполнена|Отменена")
    @Column(length = 20)
    private String status;

    public ReservationModel() { }

    public ReservationModel(Integer id, UserModel user, BookModel book,
                            LocalDate reservationDate, String status) {
        this.id = id;
        this.user = user;
        this.book = book;
        this.reservationDate = reservationDate;
        this.status = status;
    }

    public Integer getId() { return id; }
    public UserModel getUser() { return user; }
    public BookModel getBook() { return book; }
    public LocalDate getReservationDate() { return reservationDate; }
    public String getStatus() { return status; }

    public void setId(Integer id) { this.id = id; }
    public void setUser(UserModel user) { this.user = user; }
    public void setBook(BookModel book) { this.book = book; }
    public void setReservationDate(LocalDate reservationDate) { this.reservationDate = reservationDate; }
    public void setStatus(String status) { this.status = status; }
}