package com.finance.finance.service;

import com.finance.finance.dto.DashboardResponse;
import com.finance.finance.entity.Transaction;
import com.finance.finance.entity.TransactionType;
import com.finance.finance.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DashboardService {

    private final TransactionRepository repo;

    public DashboardService(TransactionRepository repo) {
        this.repo = repo;
    }

    public DashboardResponse getSummary() {

        List<Transaction> all = repo.findAll();

        double income = all.stream()
                .filter(t -> t.getType() == TransactionType.INCOME)
                .mapToDouble(Transaction::getAmount)
                .sum();

        double expense = all.stream()
                .filter(t -> t.getType() == TransactionType.EXPENSE)
                .mapToDouble(Transaction::getAmount)
                .sum();

        return new DashboardResponse(income, expense);
    }
}