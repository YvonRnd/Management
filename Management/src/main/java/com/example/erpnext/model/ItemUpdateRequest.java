package com.example.erpnext.model;

public class ItemUpdateRequest {
    private String itemCode;
    private double newRate;

    // Getters et setters
    public String getItemCode() {
        return itemCode;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public double getNewRate() {
        return newRate;
    }

    public void setNewRate(double newRate) {
        this.newRate = newRate;
    }
}