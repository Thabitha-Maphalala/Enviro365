package com.enviro365.backend.service;

import com.enviro365.backend.model.Investor;
import com.enviro365.backend.model.PortfolioItem;
import com.enviro365.backend.repository.InvestorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class InvestorService {

    @Autowired
    private InvestorRepository investorRepository;

    public Optional<Investor> getInvestorByInvestorId(String investorId) {
        return investorRepository.findByInvestorId(investorId);
    }

    public Optional<Investor> getInvestorBySaId(String saId) {
        return investorRepository.findBySaId(saId);
    }

    public Optional<Investor> getInvestorByUsername(String username) {
        return investorRepository.findByUsername(username);
    }

    public boolean isUsernameTaken(String username) {
        return investorRepository.findByUsername(username).isPresent();
    }

    public boolean isSaIdTaken(String saId) {
        return investorRepository.findBySaId(saId).isPresent();
    }

    public boolean isEmailTaken(String email) {
        return investorRepository.findByEmail(email).isPresent();
    }

    public Investor createInvestor(Investor investor) {
        return investorRepository.save(investor);
    }

    /**
     * Validates a login attempt.
     * Returns the Investor if the username exists and the password matches, otherwise empty.
     */
    public Optional<Investor> validateLogin(String username, String password) {
        Optional<Investor> investor = investorRepository.findByUsername(username);
        if (investor.isEmpty()) {
            return Optional.empty();
        }
        if (!investor.get().getPassword().equals(password)) {
            return Optional.empty();
        }
        return investor;
    }

    public Map<String, Object> getPortfolioDetails(String investorId) {
        Optional<Investor> investor = getInvestorByInvestorId(investorId);

        if (investor.isEmpty()) {
            return null;
        }

        Investor inv = investor.get();
        Map<String, Object> portfolio = new HashMap<>();

        // Identity
        portfolio.put("investorId", inv.getInvestorId());
        portfolio.put("username", inv.getUsername());
        portfolio.put("investorName", inv.getFirstName() + " " + inv.getLastName());
        portfolio.put("firstName", inv.getFirstName());
        portfolio.put("lastName", inv.getLastName());

        // Personal information
        portfolio.put("saId", inv.getSaId());
        portfolio.put("occupation", inv.getOccupation());
        portfolio.put("address", inv.getAddress());
        portfolio.put("email", inv.getEmail());
        portfolio.put("cellPhone", inv.getPhoneNumber());
        portfolio.put("dateOfBirth", inv.getDateOfBirth() != null ? inv.getDateOfBirth().toString() : null);
        portfolio.put("age", inv.getAge());
        portfolio.put("isEmployed", inv.getIsEmployed());

        // Financial profile
        portfolio.put("accountBalance", inv.getAccountBalance());
        portfolio.put("availableCash", inv.getAvailableCash());
        portfolio.put("netWorth", inv.getNetWorth());
        portfolio.put("creditScore", inv.getCreditScore());
        portfolio.put("financialGoals", inv.getFinancialGoals());
        portfolio.put("riskTolerance", inv.getRiskTolerance());
        portfolio.put("investmentHorizon", inv.getInvestmentHorizon());

        // Holdings — reshaped to match the frontend's expected field names
        // (symbol, name, type, quantity, price) rather than the raw entity's
        // (symbol, name, category, quantity, unitPrice).
        List<PortfolioItem> holdingsList = inv.getHoldings() != null ? inv.getHoldings() : new ArrayList<>();
        List<Map<String, Object>> holdings = new ArrayList<>();
        double totalHoldingValue = 0.0;

        for (PortfolioItem item : holdingsList) {
            Map<String, Object> holding = new HashMap<>();
            holding.put("symbol", item.getSymbol());
            holding.put("name", item.getName());
            holding.put("type", item.getCategory());
            holding.put("quantity", item.getQuantity());
            holding.put("price", item.getUnitPrice());
            holding.put("currency", "ZAR");
            holdings.add(holding);
            totalHoldingValue += item.getTotalValue();
        }

        portfolio.put("holdings", holdings);
        portfolio.put("totalHoldingValue", totalHoldingValue);
        portfolio.put("totalPortfolioValue", inv.getAccountBalance() + totalHoldingValue);

        return portfolio;
    }

    public Investor updateInvestorBalance(String investorId, Double newBalance) {
        Optional<Investor> investor = getInvestorByInvestorId(investorId);

        if (investor.isEmpty()) {
            return null;
        }

        Investor inv = investor.get();
        inv.setAvailableCash(newBalance);
        inv.setAccountBalance(inv.getNetWorth() - (inv.getNetWorth() - newBalance));
        return investorRepository.save(inv);
    }
}
