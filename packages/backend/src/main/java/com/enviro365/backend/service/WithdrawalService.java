package com.enviro365.backend.service;

import com.enviro365.backend.model.InvestorPortfolio;
import com.enviro365.backend.model.WithdrawalRequest;
import com.enviro365.backend.model.WithdrawalResponse;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class WithdrawalService {

    public WithdrawalResponse submitWithdrawal(WithdrawalRequest request, InvestorPortfolio portfolio) {
        if (request == null || request.getInvestorId() == null || request.getInvestorId().isBlank()) {
            return new WithdrawalResponse(null, null, 0, "REJECTED", "Investor ID is required.");
        }

        if (request.getAmount() <= 0) {
            return new WithdrawalResponse(null, request.getInvestorId(), request.getAmount(), "REJECTED", "Withdrawal amount must be greater than 0.");
        }

        if (request.getAmount() > portfolio.getAvailableForWithdrawal()) {
            return new WithdrawalResponse(null, request.getInvestorId(), request.getAmount(), "REJECTED", "Withdrawal amount exceeds available cash balance.");
        }

        String id = UUID.randomUUID().toString();
        return new WithdrawalResponse(
                id,
                request.getInvestorId(),
                request.getAmount(),
                "APPROVED",
                "Withdrawal request submitted successfully."
        );
    }
}
