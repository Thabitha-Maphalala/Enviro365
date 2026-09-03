package com.enviro365.backend.controller;

import com.enviro365.backend.dto.LoginRequest;
import com.enviro365.backend.dto.RegisterRequest;
import com.enviro365.backend.model.Investor;
import com.enviro365.backend.service.InvestorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {

    @Autowired
    private InvestorService investorService;

    /**
     * Register a new investor account.
     * POST /api/auth/register
     */
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        Map<String, String> error = new HashMap<>();

        if (request.getUsername() == null || request.getUsername().trim().isEmpty()) {
            error.put("error", "Username is required");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }
        if (investorService.isUsernameTaken(request.getUsername().trim())) {
            error.put("error", "Username already exists");
            return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
        }
        if (request.getSaId() != null && investorService.isSaIdTaken(request.getSaId())) {
            error.put("error", "An account with this SA ID already exists");
            return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
        }
        if (request.getEmail() != null && investorService.isEmailTaken(request.getEmail())) {
            error.put("error", "An account with this email already exists");
            return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
        }

        try {
            Investor investor = new Investor();
            investor.setInvestorId("INV-" + java.util.UUID.randomUUID().toString().substring(0, 9).toUpperCase());
            investor.setUsername(request.getUsername().trim());
            investor.setPassword(request.getPassword());
            investor.setFirstName(request.getFirstName());
            investor.setLastName(request.getLastName());
            investor.setDateOfBirth(LocalDate.parse(request.getDateOfBirth()));
            investor.setSaId(request.getSaId());
            investor.setOccupation(request.getOccupation());
            investor.setAddress(request.getAddress());
            investor.setEmail(request.getEmail());
            investor.setPhoneNumber(request.getPhoneNumber());
            investor.setFinancialGoals(request.getFinancialGoals());
            investor.setRiskTolerance(request.getRiskTolerance());
            investor.setInvestmentHorizon(request.getInvestmentHorizon());
            investor.setCreditScore(request.getCreditScore());
            investor.setNetWorth(request.getNetWorth());
            investor.setAccountBalance(request.getNetWorth() * 0.6);
            investor.setAvailableCash(request.getNetWorth() * 0.4);
            investor.setIsEmployed(true);
            investor.setHoldings(new ArrayList<>());

            Investor saved = investorService.createInvestor(investor);
            Map<String, Object> portfolio = investorService.getPortfolioDetails(saved.getInvestorId());

            return ResponseEntity.status(HttpStatus.CREATED).body(portfolio);
        } catch (Exception e) {
            error.put("error", "Registration failed: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    /**
     * Log in with username and password.
     * POST /api/auth/login
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        Map<String, String> error = new HashMap<>();

        if (request.getUsername() == null || request.getUsername().trim().isEmpty()
                || request.getPassword() == null || request.getPassword().trim().isEmpty()) {
            error.put("error", "Please enter your username and password.");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }

        Optional<Investor> existing = investorService.getInvestorByUsername(request.getUsername().trim());
        if (existing.isEmpty()) {
            error.put("error", "User does not exist, create account");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error);
        }

        Optional<Investor> validated = investorService.validateLogin(request.getUsername().trim(), request.getPassword());
        if (validated.isEmpty()) {
            error.put("error", "Incorrect password. Please try again.");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error);
        }

        Map<String, Object> portfolio = investorService.getPortfolioDetails(validated.get().getInvestorId());
        return ResponseEntity.ok(portfolio);
    }
}
