package com.finance.finance.controller;

import com.finance.finance.dto.DashboardResponse;
import com.finance.finance.service.DashboardService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    private final DashboardService service;

    public DashboardController(DashboardService service) {
        this.service = service;
    }

    @GetMapping("/summary")
    public DashboardResponse getSummary() {
        return service.getSummary();
    }
}