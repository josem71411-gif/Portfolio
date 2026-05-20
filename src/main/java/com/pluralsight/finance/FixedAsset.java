package com.pluralsight.finance;

//          Abstract class
public abstract class FixedAsset implements Valuable {
//          Common fields shared by fixed assets
    private String name;
    private double marketValue;

//  constructors
    public FixedAsset(String name, double marketValue) {
       this.name = name;
       this.marketValue = marketValue;
    }

    // Getters
    public String getName() {
        return name;
    }

    public double getMarketValue() {
        return marketValue;
    }
//  Setters
    public void setMarketValue(double marketValue) {
        this.marketValue = marketValue;
    }
    // All fixed assets return their market value
    @Override
    public double getValue() {
        return marketValue;
    }
}
