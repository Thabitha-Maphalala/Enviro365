package com.enviro365.backend.service;

import com.enviro365.backend.model.InvestorPortfolio;
import com.enviro365.backend.model.PortfolioItem;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PortfolioService {

    public InvestorPortfolio getPortfolio() {
        return new InvestorPortfolio(
                "INV-1001",
                "Alicia Thompson",
                25000.00,
                List.of(
                        new PortfolioItem("AAPL", "Apple Inc.", "Technology", 120.0, 182.45),
                        new PortfolioItem("MSFT", "Microsoft", "Technology", 85.0, 408.21),
                        new PortfolioItem("V", "Visa Inc.", "Financial Services", 160.0, 276.90),
                        new PortfolioItem("BND", "Vanguard Bond ETF", "Fixed Income", 220.0, 72.18),
                        new PortfolioItem("USO", "US Oil Fund", "Energy", 75.0, 68.35)
                )
        );
    }
}