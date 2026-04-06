package com.finance.finance.dto;

import com.finance.finance.entity.Transaction;
import java.time.LocalDate;

public class TransactionResponseDTO {

    private Long id;
    private double amount;
    private String type;
    private String category;
    private LocalDate date;
    private String description;

    public TransactionResponseDTO(Transaction t) {
        this.id = t.getId();
        this.amount = t.getAmount();
        this.type = t.getType().name();
        this.category = t.getCategory();
        this.date = t.getDate();
        this.description = t.getDescription();
    }

    public Long getId() { return id; }
    public double getAmount() { return amount; }
    public String getType() { return type; }
    public String getCategory() { return category; }
    public LocalDate getDate() { return date; }
    public String getDescription() { return description; }
}