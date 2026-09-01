package com.enviro365.backend.model;

public class WithdrawalRequest {
    private String investorId;
    private Double amount;
    private String reason;
    private Integer durationMonths;

    public WithdrawalRequest() {
    }

    public WithdrawalRequest(String investorId, Double amount, String reason, Integer durationMonths) {
        this.investorId = investorId;
        this.amount = amount;
        this.reason = reason;
        this.durationMonths = durationMonths;
    }

    public String getInvestorId() {
        return investorId;
    }

    public void setInvestorId(String investorId) {
        this.investorId = investorId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public Integer getDurationMonths() {
        return durationMonths;
    }

    public void setDurationMonths(Integer durationMonths) {
        this.durationMonths = durationMonths;
    }
}

    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
