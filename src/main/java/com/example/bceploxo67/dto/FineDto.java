package com.example.bceploxo67.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Schema(description = "Штраф")
public class FineDto {

    @Schema(description = "ID штрафа", example = "1")
    private Integer id;

    @NotNull(message = "Укажите ID выдачи")
    @Schema(description = "ID выдачи", example = "1")
    private Integer loanId;

    @NotNull(message = "Сумма штрафа обязательна")
    @DecimalMin(value = "0.00")
    @Schema(description = "Сумма", example = "100.00")
    private BigDecimal amount;

    @Size(max = 255)
    @Schema(description = "Причина", example = "Просрочка")
    private String reason;

    @NotNull(message = "Дата начисления обязательна")
    @PastOrPresent
    @Schema(description = "Дата начисления", example = "2026-01-01")
    private LocalDate accrualDate;

    @NotNull(message = "Укажите, оплачен ли штраф")
    @Schema(description = "Оплачен", example = "false")
    private Boolean paid;

    public FineDto() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getLoanId() { return loanId; }
    public void setLoanId(Integer loanId) { this.loanId = loanId; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
    public LocalDate getAccrualDate() { return accrualDate; }
    public void setAccrualDate(LocalDate accrualDate) { this.accrualDate = accrualDate; }
    public Boolean getPaid() { return paid; }
    public void setPaid(Boolean paid) { this.paid = paid; }
}