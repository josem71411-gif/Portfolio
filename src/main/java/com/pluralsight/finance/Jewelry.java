package com.pluralsight.finance;

// Child class
public class Jewelry extends FixedAsset {
    //Specific property for jewelery
    private double karat;
    //Constructor
    public Jewelry(String name,
                   double marketValue,
                   double karat) {
       //Call parent Constructor
        super(name, marketValue);
        this.karat = karat;
    }
    //getter
    public double getKarat() {
        return karat;
    }
    //Override getValue()
    @Override
    public double getValue() {
        return getMarketValue();
    }



}
