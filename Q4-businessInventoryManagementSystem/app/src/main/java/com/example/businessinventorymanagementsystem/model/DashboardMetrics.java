package com.example.businessinventorymanagementsystem.model;

public class DashboardMetrics {
    private final int totalProducts;
    private final int lowStockCount;
    private final double inventoryValue;
    private final double totalSales;

    public DashboardMetrics(int totalProducts, int lowStockCount, double inventoryValue, double totalSales) {
        this.totalProducts = totalProducts;
        this.lowStockCount = lowStockCount;
        this.inventoryValue = inventoryValue;
        this.totalSales = totalSales;
    }

    public int getTotalProducts() {
        return totalProducts;
    }

    public int getLowStockCount() {
        return lowStockCount;
    }

    public double getInventoryValue() {
        return inventoryValue;
    }

    public double getTotalSales() {
        return totalSales;
    }
}
