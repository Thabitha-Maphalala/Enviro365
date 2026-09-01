package com.enviro365.backend.model;

public class WithdrawalResponse {
    private String id;
    private String investorId;
    private double amount;
    private String status;
    private String message;

    public WithdrawalResponse() {
    }

    public WithdrawalResponse(String id, String investorId, double amount, String status, String message) {
        this.id = id;
        this.investorId = investorId;
        this.amount = amount;
        this.status = status;
        this.message = message;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getInvestorId() {
        return investorId;
    }

    public void setInvestorId(String investorId) {
        this.investorId = investorId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
