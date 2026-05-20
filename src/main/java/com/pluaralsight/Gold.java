package com.pluaralsight;
//Gold is a fixed asset, so child class for FixedAsset
public class Gold extends FixedAsset {


    //gold-specific field
    private double weight;


    //Constructor
    public Gold(String name,
                double marketValue,
                double weight) {


        //Calling FixedAsset
        super(name, marketValue);
        this.weight = weight;
    }

    //Getter
    public double getWeight() {
        return weight;
    }
    //Override the getValue
    @Override
    public double getValue(){
        return getMarketValue();
    }
}
