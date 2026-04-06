package com.finance.finance.service;

import com.finance.finance.entity.*;
import com.finance.finance.repository.TransactionRepository;

import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository repo;

    public TransactionService(TransactionRepository repo) {
        this.repo = repo;
    }

    // CREATE
    public Transaction create(Transaction t) {
        return repo.save(t);
    }

    // GET ALL
    public List<Transaction> getAll() {
        return repo.findAll();
    }

    // UPDATE
    public Transaction update(Long id, Transaction updated) {

        Transaction existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        existing.setAmount(updated.getAmount());
        existing.setType(updated.getType());
        existing.setCategory(updated.getCategory());
        existing.setDate(updated.getDate());
        existing.setDescription(updated.getDescription());

        return repo.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new RuntimeException("Transaction not found");
        }
        repo.deleteById(id);
    }

    // FILTER
    public List<Transaction> filter(TransactionType type, String category, LocalDate date) {

        if (type != null && category != null && date != null) {
            return repo.findByTypeAndCategoryAndDate(type, category, date);
        }

        if (type != null) return repo.findByType(type);
        if (category != null) return repo.findByCategory(category);
        if (date != null) return repo.findByDate(date);

        return repo.findAll();
    }

    // DATE RANGE
    public List<Transaction> dateRange(LocalDate start, LocalDate end) {
        return repo.findByDateBetween(start, end);
    }

    // PAGINATION + SORTING
    public Page<Transaction> getPaged(int page, int size, String sortBy, String direction) {

        Sort sort = direction.equalsIgnoreCase("desc") ?
                Sort.by(sortBy).descending() :
                Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return repo.findAll(pageable);
    }
}