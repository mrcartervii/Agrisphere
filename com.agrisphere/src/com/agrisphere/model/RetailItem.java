package com.agrisphere.model;

public class RetailItem {
    private String description;
    private double unitsOnHand;
    private double price;

    public RetailItem(String description, double unitsOnHand, double price) {
        this.description = description;
        this.unitsOnHand = unitsOnHand;
        this.price = price;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setUnitsOnHand(double unitsOnHand) {
        this.unitsOnHand = unitsOnHand;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public double getUnitsOnHand() {
        return unitsOnHand;
    }

    public double getPrice() {
        return price;
    }
}
