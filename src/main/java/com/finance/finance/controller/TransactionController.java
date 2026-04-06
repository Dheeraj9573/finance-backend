package com.finance.finance.controller;

import com.finance.finance.dto.TransactionResponseDTO;
import com.finance.finance.entity.*;
import com.finance.finance.service.TransactionService;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    public TransactionResponseDTO create(@Valid @RequestBody Transaction t) {
        return new TransactionResponseDTO(service.create(t));
    }

    // GET ALL
    @GetMapping
    public List<TransactionResponseDTO> getAll() {
        return service.getAll().stream()
                .map(TransactionResponseDTO::new)
                .collect(Collectors.toList());
    }

    // UPDATE
    @PutMapping("/{id}")
    public TransactionResponseDTO update(@PathVariable Long id,
                                         @RequestBody Transaction t) {
        return new TransactionResponseDTO(service.update(id, t));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Transaction deleted successfully";
    }

    // FILTER
    @GetMapping("/filter")
    public List<TransactionResponseDTO> filter(
            @RequestParam(required = false) TransactionType type,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String date
    ) {

        return service.filter(
                type,
                category,
                date != null ? LocalDate.parse(date) : null
        ).stream().map(TransactionResponseDTO::new).collect(Collectors.toList());
    }

    // DATE RANGE
    @GetMapping("/range")
    public List<TransactionResponseDTO> range(
            @RequestParam String start,
            @RequestParam String end
    ) {

        return service.dateRange(
                LocalDate.parse(start),
                LocalDate.parse(end)
        ).stream().map(TransactionResponseDTO::new).collect(Collectors.toList());
    }

    // PAGINATION + SORTING
    @GetMapping("/paged")
    public Page<Transaction> paged(
            @RequestParam int page,
            @RequestParam int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ) {

        return service.getPaged(page, size, sortBy, direction);
    }
}