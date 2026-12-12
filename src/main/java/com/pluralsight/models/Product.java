package com.pluralsight.models;

import java.math.BigDecimal;

public class Product {

    private int productId;
    private String productName;
    private BigDecimal unitPrice;
    private int unitsInStock;

    public Product(int productId, String productName, BigDecimal unitPrice, int unitsInStock) {
        this.productId = productId;
        this.productName = productName;
        this.unitPrice = unitPrice;
        this.unitsInStock = unitsInStock;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public int getUnitsInStock() {
        return unitsInStock;
    }

    @Override
    public String toString() {
        return String.format("%-4d  %-35s  %8.2f  %5d", productId, productName, unitPrice, unitsInStock);
    }

}
