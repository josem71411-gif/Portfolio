package com.pluralsight.finance;

//Gold is a fixed asset, so child class for FixedAsset
public class Gold extends FixedAsset {


    //gold-specific field
    private double weight;

    private static final double goldPerOunce = 2400;
    //Constructor
    public Gold(String name,
                double weight) {


        //Calling FixedAsset
        super(name, 0);
        this.weight = weight;
    }

    //Getter
    public double getWeight() {
        return weight;
    }
    //Override the getValue
    @Override
    public double getValue(){
        return weight * goldPerOunce;
    }
}
