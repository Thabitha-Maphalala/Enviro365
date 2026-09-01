package com.enviro365.backend.model;

import java.util.List;

public class InvestorPortfolio {
    private String investorId;
    private String investorName;
    private double cashBalance;
    private List<PortfolioItem> holdings;

    public InvestorPortfolio() {
    }

    public InvestorPortfolio(String investorId, String investorName, double cashBalance, List<PortfolioItem> holdings) {
        this.investorId = investorId;
        this.investorName = investorName;
        this.cashBalance = cashBalance;
        this.holdings = holdings;
    }

    public String getInvestorId() {
        return investorId;
    }

    public void setInvestorId(String investorId) {
        this.investorId = investorId;
    }

    public String getInvestorName() {
        return investorName;
    }

    public void setInvestorName(String investorName) {
        this.investorName = investorName;
    }

    public double getCashBalance() {
        return cashBalance;
    }

    public void setCashBalance(double cashBalance) {
        this.cashBalance = cashBalance;
    }

    public List<PortfolioItem> getHoldings() {
        return holdings;
    }

    public void setHoldings(List<PortfolioItem> holdings) {
        this.holdings = holdings;
    }

    public double getTotalPortfolioValue() {
        if (holdings == null) {
            return cashBalance;
        }
        return cashBalance + holdings.stream().mapToDouble(PortfolioItem::getMarketValue).sum();
    }

    public double getAvailableForWithdrawal() {
        return cashBalance;
    }
}
