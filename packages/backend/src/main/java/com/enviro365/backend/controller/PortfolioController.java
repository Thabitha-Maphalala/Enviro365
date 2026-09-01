package com.enviro365.backend.controller;

import com.enviro365.backend.model.InvestorPortfolio;
import com.enviro365.backend.model.WithdrawalRequest;
import com.enviro365.backend.model.WithdrawalResponse;
import com.enviro365.backend.service.PortfolioService;
import com.enviro365.backend.service.WithdrawalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class PortfolioController {

    private final PortfolioService portfolioService;
    private final WithdrawalService withdrawalService;

    public PortfolioController(PortfolioService portfolioService, WithdrawalService withdrawalService) {
        this.portfolioService = portfolioService;
        this.withdrawalService = withdrawalService;
    }

    @GetMapping("/health")
    public String health() {
        return "Backend health is OK";
    }

    @GetMapping("/portfolio")
    public InvestorPortfolio getPortfolio() {
        return portfolioService.getPortfolio();
    }

    @PostMapping("/withdrawals")
    public ResponseEntity<WithdrawalResponse> submitWithdrawal(@RequestBody WithdrawalRequest request) {
        InvestorPortfolio portfolio = portfolioService.getPortfolio();
        WithdrawalResponse response = withdrawalService.submitWithdrawal(request, portfolio);
        if ("APPROVED".equals(response.getStatus())) {
            return ResponseEntity.ok(response);
        }
        return ResponseEntity.badRequest().body(response);
    }

    @GetMapping("/reports")
    public ResponseEntity<String> getReportData() {
        InvestorPortfolio portfolio = portfolioService.getPortfolio();
        String report = "Investor: " + portfolio.getInvestorName() + "\n"
                + "Portfolio Value: $" + String.format("%,.2f", portfolio.getTotalPortfolioValue()) + "\n"
                + "Cash Balance: $" + String.format("%,.2f", portfolio.getCashBalance()) + "\n"
                + "Holdings: " + portfolio.getHoldings().size();
        return ResponseEntity.ok(report);
    }
}
