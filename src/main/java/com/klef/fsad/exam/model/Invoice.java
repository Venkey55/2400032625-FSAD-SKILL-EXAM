package com.klef.fsad.exam.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "invoice")
public class Invoice {

    @Id
    @Column(name = "invoice_id", nullable = false, updatable = false)
    @NotBlank(message = "Invoice ID must not be null or blank")
    private String invoiceId;

    @Column(nullable = false)
    @NotBlank(message = "Name must not be blank")
    private String name;

    @Column(nullable = false)
    @NotNull(message = "Date must not be null")
    private LocalDate date;

    @Column(nullable = false)
    @NotBlank(message = "Status must not be blank")
    private String status;

    @Column(nullable = false)
    @NotNull(message = "Amount must not be null")
    private BigDecimal amount;

    public Invoice() {
    }

    public Invoice(String invoiceId, String name, LocalDate date, String status, BigDecimal amount) {
        this.invoiceId = invoiceId;
        this.name = name;
        this.date = date;
        this.status = status;
        this.amount = amount;
    }

    public String getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(String invoiceId) {
        this.invoiceId = invoiceId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}
