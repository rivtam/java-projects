package com.example.businessinventorymanagementsystem.model;

public class ReportMetrics {
    private final double salesTotal;
    private final double profitTotal;
    private final double inventoryValue;
    private final int transactions;

    public ReportMetrics(double salesTotal, double profitTotal, double inventoryValue, int transactions) {
        this.salesTotal = salesTotal;
        this.profitTotal = profitTotal;
        this.inventoryValue = inventoryValue;
        this.transactions = transactions;
    }

    public double getSalesTotal() {
        return salesTotal;
    }

    public double getProfitTotal() {
        return profitTotal;
    }

    public double getInventoryValue() {
        return inventoryValue;
    }

    public int getTransactions() {
        return transactions;
    }

    public double getProfitMarginPercent() {
        if (salesTotal <= 0) {
            return 0;
        }
        return (profitTotal / salesTotal) * 100d;
    }
}
