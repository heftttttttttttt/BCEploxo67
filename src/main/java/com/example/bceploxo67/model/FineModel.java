package com.example.bceploxo67.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "fine")
public class FineModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_fine")
    private Integer id;

    @NotNull(message = "Укажите выдачу")
    @ManyToOne
    @JoinColumn(name = "id_loan", nullable = false)
    private LoanModel loan;

    @NotNull(message = "Сумма штрафа обязательна")
    @DecimalMin(value = "0.00", message = "Сумма не может быть отрицательной")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    @Size(max = 255)
    @Column(length = 255)
    private String reason;

    @NotNull(message = "Дата начисления обязательна")
    @PastOrPresent
    @Column(name = "accrual_date", nullable = false)
    private LocalDate accrualDate;

    @NotNull(message = "Укажите, оплачен ли штраф")
    @Column(nullable = false)
    private Boolean paid;

    public FineModel() { }

    public FineModel(Integer id, LoanModel loan, BigDecimal amount,
                     String reason, LocalDate accrualDate, Boolean paid) {
        this.id = id;
        this.loan = loan;
        this.amount = amount;
        this.reason = reason;
        this.accrualDate = accrualDate;
        this.paid = paid;
    }

    public Integer getId() { return id; }
    public LoanModel getLoan() { return loan; }
    public BigDecimal getAmount() { return amount; }
    public String getReason() { return reason; }
    public LocalDate getAccrualDate() { return accrualDate; }
    public Boolean getPaid() { return paid; }

    public void setId(Integer id) { this.id = id; }
    public void setLoan(LoanModel loan) { this.loan = loan; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public void setReason(String reason) { this.reason = reason; }
    public void setAccrualDate(LocalDate accrualDate) { this.accrualDate = accrualDate; }
    public void setPaid(Boolean paid) { this.paid = paid; }
}