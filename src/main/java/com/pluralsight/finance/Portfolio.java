package com.pluralsight.finance;

import java.util.ArrayList;
public class Portfolio implements Valuable {
    private String name;
    private String owner;

    //ArrayList can store any object that implemtes valuable
    private ArrayList<Valuable> assets;

    public Portfolio(String name, String owner) {
        this.name = name;
        this.owner = owner;

        assets = new ArrayList<>();
    }
    public void add(Valuable asset) {
        assets.add(asset);
    }
    @Override
    public double getValue(){
        double total = 0;
        for (Valuable asset : assets) {
            total += asset.getValue();
        }
        return total;
    }
}
