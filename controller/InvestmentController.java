package com.yieldtrack.controller;

import com.yieldtrack.service.PortfolioService;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;

@RestController
@RequestMapping("/api/invest")
public class InvestmentController {

    private final PortfolioService portfolioService;

    public InvestmentController(PortfolioService portfolioService) {
        this.portfolioService = portfolioService;
    }

    @PostMapping("/bond")
    public String buyBond(@RequestParam Long userId, @RequestParam BigDecimal amount) {
        // TODO: Extract User ID from JWT Token for security
        portfolioService.investInAsset(userId, 101L, amount);
        return "Investment Request Processing...";
    }
}