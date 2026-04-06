package com.finance.finance.repository;

import com.finance.finance.entity.Transaction;
import com.finance.finance.entity.TransactionType;

import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByType(TransactionType type);
    List<Transaction> findByCategory(String category);
    List<Transaction> findByDate(LocalDate date);

    List<Transaction> findByTypeAndCategoryAndDate(
            TransactionType type,
            String category,
            LocalDate date
    );

    // 🔥 DATE RANGE
    List<Transaction> findByDateBetween(LocalDate start, LocalDate end);

    // 🔥 PAGINATION
    Page<Transaction> findAll(Pageable pageable);
}