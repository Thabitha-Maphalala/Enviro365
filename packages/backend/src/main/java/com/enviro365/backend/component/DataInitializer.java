package com.enviro365.backend.component;

import com.enviro365.backend.model.Investor;
import com.enviro365.backend.model.PortfolioItem;
import com.enviro365.backend.model.Withdrawal;
import com.enviro365.backend.model.WithdrawalStatus;
import com.enviro365.backend.repository.InvestorRepository;
import com.enviro365.backend.repository.WithdrawalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
public class DataInitializer {

    @Autowired
    private InvestorRepository investorRepository;

    @Autowired
    private WithdrawalRepository withdrawalRepository;

    @EventListener(ApplicationReadyEvent.class)
    public void initializeData() {
        // Check if data already exists
        if (investorRepository.findByInvestorId("INV-ABC123DEF").isPresent()) {
            return; // Data already initialized
        }

        // Create sample investors
        createSampleInvestors();
    }

    private void createSampleInvestors() {
        // Investor 1: John Doe - Employed, Good credit, Active
        Investor investor1 = new Investor();
        investor1.setInvestorId("INV-ABC123DEF");
        investor1.setUsername("johndoe");
        investor1.setPassword("password1");
        investor1.setFirstName("John");
        investor1.setLastName("Doe");
        investor1.setSaId("8901234567890");
        investor1.setOccupation("Software Engineer");
        investor1.setAddress("123 Tech Avenue, Johannesburg");
        investor1.setEmail("john.doe@example.com");
        investor1.setPhoneNumber("0712345678");
        investor1.setDateOfBirth(LocalDate.of(1985, 5, 15));
        investor1.setIsEmployed(true);
        investor1.setCreditScore(750);
        investor1.setNetWorth(2000000.00);
        investor1.setAccountBalance(1200000.00);
        investor1.setAvailableCash(800000.00);
        investor1.setFinancialGoals("Grow long-term wealth and retire comfortably");
        investor1.setRiskTolerance("moderate");
        investor1.setInvestmentHorizon(10);

        // Add portfolio items for Investor 1
        List<PortfolioItem> portfolio1 = new ArrayList<>();

        PortfolioItem stock1 = new PortfolioItem();
        stock1.setSymbol("AAPL");
        stock1.setName("Apple Inc. (Stock)");
        stock1.setCategory("Stock");
        stock1.setQuantity(100.0);
        stock1.setUnitPrice(15600.00);
        stock1.setInvestor(investor1);
        portfolio1.add(stock1);

        PortfolioItem stock2 = new PortfolioItem();
        stock2.setSymbol("MSFT");
        stock2.setName("Microsoft Corp. (Stock)");
        stock2.setCategory("Stock");
        stock2.setQuantity(50.0);
        stock2.setUnitPrice(12480.00);
        stock2.setInvestor(investor1);
        portfolio1.add(stock2);

        PortfolioItem bond1 = new PortfolioItem();
        bond1.setSymbol("GOV-BOND-10Y");
        bond1.setName("South African Government Bond 10Y");
        bond1.setCategory("Bond");
        bond1.setQuantity(20.0);
        bond1.setUnitPrice(10400.00);
        bond1.setInvestor(investor1);
        portfolio1.add(bond1);

        investor1.setHoldings(portfolio1);

        Investor savedInvestor1 = investorRepository.save(investor1);

        // Add sample withdrawals for Investor 1
        Withdrawal withdrawal1 = new Withdrawal();
        withdrawal1.setInvestor(savedInvestor1);
        withdrawal1.setAmount(50000.00);
        withdrawal1.setBalanceBefore(1200000.00);
        withdrawal1.setBalanceAfter(1150000.00);
        withdrawal1.setDurationMonths(12);
        withdrawal1.setInterestRate(7.4);
        withdrawal1.setEstimatedInterest(7400.00);
        withdrawal1.setReason("Investment opportunity");
        withdrawal1.setStatus(WithdrawalStatus.APPROVED);
        withdrawal1.setCreatedAt(LocalDateTime.now().minusDays(10));
        withdrawalRepository.save(withdrawal1);

        Withdrawal withdrawal2 = new Withdrawal();
        withdrawal2.setInvestor(savedInvestor1);
        withdrawal2.setAmount(100000.00);
        withdrawal2.setBalanceBefore(1150000.00);
        withdrawal2.setBalanceAfter(1050000.00);
        withdrawal2.setDurationMonths(18);
        withdrawal2.setInterestRate(7.4);
        withdrawal2.setEstimatedInterest(16650.00);
        withdrawal2.setReason("Emergency fund");
        withdrawal2.setStatus(WithdrawalStatus.APPROVED);
        withdrawal2.setCreatedAt(LocalDateTime.now().minusDays(5));
        withdrawalRepository.save(withdrawal2);

        // Investor 2: Sarah Johnson - Self-employed, Lower credit score
        Investor investor2 = new Investor();
        investor2.setInvestorId("INV-DEF456GHI");
        investor2.setUsername("sarahj");
        investor2.setPassword("password1");
        investor2.setFirstName("Sarah");
        investor2.setLastName("Johnson");
        investor2.setSaId("9012345678901");
        investor2.setOccupation("Business Owner");
        investor2.setAddress("456 Business Park, Cape Town");
        investor2.setEmail("sarah.johnson@example.com");
        investor2.setPhoneNumber("0723456789");
        investor2.setDateOfBirth(LocalDate.of(1978, 3, 22));
        investor2.setIsEmployed(true);
        investor2.setCreditScore(650);
        investor2.setNetWorth(1500000.00);
        investor2.setAccountBalance(900000.00);
        investor2.setAvailableCash(600000.00);
        investor2.setFinancialGoals("Expand my business and diversify investments");
        investor2.setRiskTolerance("aggressive");
        investor2.setInvestmentHorizon(5);

        List<PortfolioItem> portfolio2 = new ArrayList<>();

        PortfolioItem stock3 = new PortfolioItem();
        stock3.setSymbol("TSLA");
        stock3.setName("Tesla Inc. (Stock)");
        stock3.setCategory("Stock");
        stock3.setQuantity(30.0);
        stock3.setUnitPrice(15600.00);
        stock3.setInvestor(investor2);
        portfolio2.add(stock3);

        PortfolioItem bond2 = new PortfolioItem();
        bond2.setSymbol("CORP-BOND-5Y");
        bond2.setName("Corporate Bond 5Y");
        bond2.setCategory("Bond");
        bond2.setQuantity(40.0);
        bond2.setUnitPrice(9360.00);
        bond2.setInvestor(investor2);
        portfolio2.add(bond2);

        investor2.setHoldings(portfolio2);

        Investor savedInvestor2 = investorRepository.save(investor2);

        // Add sample withdrawal for Investor 2
        Withdrawal withdrawal3 = new Withdrawal();
        withdrawal3.setInvestor(savedInvestor2);
        withdrawal3.setAmount(30000.00);
        withdrawal3.setBalanceBefore(900000.00);
        withdrawal3.setBalanceAfter(870000.00);
        withdrawal3.setDurationMonths(6);
        withdrawal3.setInterestRate(7.4);
        withdrawal3.setEstimatedInterest(2220.00);
        withdrawal3.setReason("Business expansion");
        withdrawal3.setStatus(WithdrawalStatus.APPROVED);
        withdrawal3.setCreatedAt(LocalDateTime.now().minusDays(15));
        withdrawalRepository.save(withdrawal3);

        // Investor 3: Michael Thompson - High net worth, Excellent credit
        Investor investor3 = new Investor();
        investor3.setInvestorId("INV-GHI789JKL");
        investor3.setUsername("michaelt");
        investor3.setPassword("password1");
        investor3.setFirstName("Michael");
        investor3.setLastName("Thompson");
        investor3.setSaId("7812345678901");
        investor3.setOccupation("Financial Advisor");
        investor3.setAddress("789 Premium Street, Sandton");
        investor3.setEmail("michael.thompson@example.com");
        investor3.setPhoneNumber("0734567890");
        investor3.setDateOfBirth(LocalDate.of(1972, 8, 10));
        investor3.setIsEmployed(true);
        investor3.setCreditScore(800);
        investor3.setNetWorth(5000000.00);
        investor3.setAccountBalance(3000000.00);
        investor3.setAvailableCash(2000000.00);
        investor3.setFinancialGoals("Preserve capital and generate passive income");
        investor3.setRiskTolerance("conservative");
        investor3.setInvestmentHorizon(10);

        List<PortfolioItem> portfolio3 = new ArrayList<>();

        PortfolioItem stock4 = new PortfolioItem();
        stock4.setSymbol("BRK");
        stock4.setName("Berkshire Hathaway (Stock)");
        stock4.setCategory("Stock");
        stock4.setQuantity(200.0);
        stock4.setUnitPrice(16640.00);
        stock4.setInvestor(investor3);
        portfolio3.add(stock4);

        PortfolioItem stock5 = new PortfolioItem();
        stock5.setSymbol("JPM");
        stock5.setName("JPMorgan Chase (Stock)");
        stock5.setCategory("Stock");
        stock5.setQuantity(150.0);
        stock5.setUnitPrice(12480.00);
        stock5.setInvestor(investor3);
        portfolio3.add(stock5);

        PortfolioItem bond3 = new PortfolioItem();
        bond3.setSymbol("GOVT-BOND-20Y");
        bond3.setName("Government Bond 20Y");
        bond3.setCategory("Bond");
        bond3.setQuantity(100.0);
        bond3.setUnitPrice(9880.00);
        bond3.setInvestor(investor3);
        portfolio3.add(bond3);

        investor3.setHoldings(portfolio3);

        Investor savedInvestor3 = investorRepository.save(investor3);

        // Add withdrawals for Investor 3
        Withdrawal withdrawal4 = new Withdrawal();
        withdrawal4.setInvestor(savedInvestor3);
        withdrawal4.setAmount(200000.00);
        withdrawal4.setBalanceBefore(3000000.00);
        withdrawal4.setBalanceAfter(2800000.00);
        withdrawal4.setDurationMonths(24);
        withdrawal4.setInterestRate(7.4);
        withdrawal4.setEstimatedInterest(29600.00);
        withdrawal4.setReason("Real estate investment");
        withdrawal4.setStatus(WithdrawalStatus.APPROVED);
        withdrawal4.setCreatedAt(LocalDateTime.now().minusDays(20));
        withdrawalRepository.save(withdrawal4);

        // Investor 4: Lisa Anderson - Unemployed, Will fail validation
        Investor investor4 = new Investor();
        investor4.setInvestorId("INV-JKL012MNO");
        investor4.setUsername("lisaa");
        investor4.setPassword("password1");
        investor4.setFirstName("Lisa");
        investor4.setLastName("Anderson");
        investor4.setSaId("5634567890123");
        investor4.setOccupation("Student");
        investor4.setAddress("999 Student Lane, Pretoria");
        investor4.setEmail("lisa.anderson@example.com");
        investor4.setPhoneNumber("0745678901");
        investor4.setDateOfBirth(LocalDate.of(1995, 12, 5));
        investor4.setIsEmployed(false); // Not employed - will fail rule 4
        investor4.setCreditScore(580); // Low credit score - will fail rule 5
        investor4.setNetWorth(500000.00);
        investor4.setAccountBalance(300000.00);
        investor4.setAvailableCash(200000.00);
        investor4.setFinancialGoals("Start building an investment portfolio");
        investor4.setRiskTolerance("moderate");
        investor4.setInvestmentHorizon(3);

        List<PortfolioItem> portfolio4 = new ArrayList<>();

        PortfolioItem etf1 = new PortfolioItem();
        etf1.setSymbol("VTI");
        etf1.setName("Vanguard Total Stock Market ETF");
        etf1.setCategory("Stock");
        etf1.setQuantity(100.0);
        etf1.setUnitPrice(3120.00);
        etf1.setInvestor(investor4);
        portfolio4.add(etf1);

        investor4.setHoldings(portfolio4);
        investorRepository.save(investor4);

        // Investor 5: Robert Miller - Senior citizen, Age > 65 for retirement testing
        Investor investor5 = new Investor();
        investor5.setInvestorId("INV-MNO345PQR");
        investor5.setUsername("robertm");
        investor5.setPassword("password1");
        investor5.setFirstName("Robert");
        investor5.setLastName("Miller");
        investor5.setSaId("4567890123456");
        investor5.setOccupation("Retired");
        investor5.setAddress("321 Sunset Road, Durban");
        investor5.setEmail("robert.miller@example.com");
        investor5.setPhoneNumber("0756789012");
        investor5.setDateOfBirth(LocalDate.of(1955, 6, 12)); // Age 69 (> 65)
        investor5.setIsEmployed(false); // Retired
        investor5.setCreditScore(700);
        investor5.setNetWorth(2500000.00);
        investor5.setAccountBalance(1500000.00);
        investor5.setAvailableCash(1000000.00);
        investor5.setFinancialGoals("Generate steady retirement income");
        investor5.setRiskTolerance("conservative");
        investor5.setInvestmentHorizon(10);

        List<PortfolioItem> portfolio5 = new ArrayList<>();

        PortfolioItem divStock = new PortfolioItem();
        divStock.setSymbol("DIVIDEND-ETFS");
        divStock.setName("High Dividend ETF Portfolio");
        divStock.setCategory("Stock");
        divStock.setQuantity(300.0);
        divStock.setUnitPrice(5200.00);
        divStock.setInvestor(investor5);
        portfolio5.add(divStock);

        PortfolioItem safeBond = new PortfolioItem();
        safeBond.setSymbol("SAFE-BOND-30Y");
        safeBond.setName("Safe Bond 30Y");
        safeBond.setCategory("Bond");
        safeBond.setQuantity(150.0);
        safeBond.setUnitPrice(8840.00);
        safeBond.setInvestor(investor5);
        portfolio5.add(safeBond);

        investor5.setHoldings(portfolio5);
        investorRepository.save(investor5);

        System.out.println("✓ Sample data initialized successfully!");
        System.out.println("  - 5 sample investors created");
        System.out.println("  - Login with: johndoe / password1, sarahj / password1, michaelt / password1, lisaa / password1, robertm / password1");
        System.out.println("  - H2 Console available at: http://localhost:8080/h2-console");
    }
}
