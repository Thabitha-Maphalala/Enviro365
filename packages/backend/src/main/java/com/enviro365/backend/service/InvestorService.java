package com.enviro365.backend.service;

import com.enviro365.backend.model.Investor;
import com.enviro365.backend.model.PortfolioItem;
import com.enviro365.backend.repository.InvestorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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

    public Investor createInvestor(Investor investor) {
        return investorRepository.save(investor);
    }

    public Map<String, Object> getPortfolioDetails(String investorId) {
        Optional<Investor> investor = getInvestorByInvestorId(investorId);
        
        if (investor.isEmpty()) {
            return null;
        }

        Investor inv = investor.get();
        Map<String, Object> portfolio = new HashMap<>();
        
        portfolio.put("investorId", inv.getInvestorId());
        portfolio.put("investorName", inv.getFirstName() + " " + inv.getLastName());
        portfolio.put("accountBalance", inv.getAccountBalance());
        portfolio.put("availableCash", inv.getAvailableCash());
        portfolio.put("netWorth", inv.getNetWorth());
        portfolio.put("creditScore", inv.getCreditScore());
        portfolio.put("age", inv.getAge());
        portfolio.put("isEmployed", inv.getIsEmployed());
        
        List<PortfolioItem> holdings = inv.getHoldings();
        double totalHoldingValue = holdings.stream()
                .mapToDouble(PortfolioItem::getTotalValue)
                .sum();
        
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
