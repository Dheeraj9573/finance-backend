package com.finance.finance.dto;

import com.finance.finance.entity.TransactionType;
import java.time.LocalDate;

public class TransactionRequest {
    public double amount;
    public TransactionType type;
    public String category;
    public LocalDate date;
    public String description;
}