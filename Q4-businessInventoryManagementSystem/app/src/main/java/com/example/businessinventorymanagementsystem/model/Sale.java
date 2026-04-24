package com.example.businessinventorymanagementsystem.model;

public class Sale {
    private final int id;
    private final int productId;
    private final String productName;
    private final int quantity;
    private final double unitPrice;
    private final double profit;
    private final String saleDate;

    public Sale(int id, int productId, String productName, int quantity, double unitPrice, double profit,
                String saleDate) {
        this.id = id;
        this.productId = productId;
        this.productName = productName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.profit = profit;
        this.saleDate = saleDate;
    }

    public int getId() {
        return id;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public double getProfit() {
        return profit;
    }

    public String getSaleDate() {
        return saleDate;
    }

    public double getTotalValue() {
        return quantity * unitPrice;
    }
}
