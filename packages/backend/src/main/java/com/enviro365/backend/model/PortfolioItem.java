package com.enviro365.backend.model;

public class PortfolioItem {
    private String symbol;
    private String name;
    private String category;
    private double quantity;
    private double unitPrice;

    public PortfolioItem() {
    }

    public PortfolioItem(String symbol, String name, String category, double quantity, double unitPrice) {
        this.symbol = symbol;
        this.name = name;
        this.category = category;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getQuantity() {
        return quantity;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public double getMarketValue() {
        return quantity * unitPrice;
    }
}
