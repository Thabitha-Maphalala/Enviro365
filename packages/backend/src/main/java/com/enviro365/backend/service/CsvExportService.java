package com.enviro365.backend.service;

import com.enviro365.backend.model.Withdrawal;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.StringWriter;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class CsvExportService {

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public String exportWithdrawalHistoryToCsv(List<Withdrawal> withdrawals) throws IOException {
        StringWriter sw = new StringWriter();
        CSVFormat csvFormat = CSVFormat.DEFAULT.withHeader("Withdrawal ID", "Investor ID", "Amount (ZAR)", "Balance Before (ZAR)", 
                                                            "Balance After (ZAR)", "Duration (Months)", "Interest Rate (%)", 
                                                            "Estimated Interest (ZAR)", "Reason", "Status", "Created At");
        
        try (CSVPrinter printer = new CSVPrinter(sw, csvFormat)) {
            for (Withdrawal withdrawal : withdrawals) {
                printer.printRecord(
                    withdrawal.getId(),
                    withdrawal.getInvestor().getInvestorId(),
                    String.format("%.2f", withdrawal.getAmount()),
                    String.format("%.2f", withdrawal.getBalanceBefore()),
                    String.format("%.2f", withdrawal.getBalanceAfter()),
                    withdrawal.getDurationMonths(),
                    String.format("%.2f", withdrawal.getInterestRate()),
                    String.format("%.2f", withdrawal.getEstimatedInterest()),
                    withdrawal.getReason(),
                    withdrawal.getStatus(),
                    withdrawal.getCreatedAt().format(formatter)
                );
            }
        }
        
        return sw.toString();
    }

    public String exportPortfolioStatementToCsv(String investorId, String investorName, Double accountBalance, 
                                               Double availableCash, Double netWorth, Integer creditScore, 
                                               List<Withdrawal> recentWithdrawals) throws IOException {
        StringWriter sw = new StringWriter();
        CSVFormat csvFormat = CSVFormat.DEFAULT.withHeader("Field", "Value");
        
        try (CSVPrinter printer = new CSVPrinter(sw, csvFormat)) {
            // Portfolio Summary
            printer.printRecord("PORTFOLIO SUMMARY", "");
            printer.printRecord("Investor ID", investorId);
            printer.printRecord("Investor Name", investorName);
            printer.printRecord("Account Balance (ZAR)", String.format("%.2f", accountBalance));
            printer.printRecord("Available Cash (ZAR)", String.format("%.2f", availableCash));
            printer.printRecord("Net Worth (ZAR)", String.format("%.2f", netWorth));
            printer.printRecord("Credit Score", creditScore);
            printer.printRecord("Generated At", java.time.LocalDateTime.now().format(formatter));
            
            printer.printRecord("", "");
            printer.printRecord("RECENT WITHDRAWALS", "");
            printer.printRecord("Withdrawal ID", "Amount (ZAR)", "Status", "Created At");
            
            for (Withdrawal withdrawal : recentWithdrawals) {
                printer.printRecord(
                    withdrawal.getId(),
                    String.format("%.2f", withdrawal.getAmount()),
                    withdrawal.getStatus(),
                    withdrawal.getCreatedAt().format(formatter)
                );
            }
        }
        
        return sw.toString();
    }
}
