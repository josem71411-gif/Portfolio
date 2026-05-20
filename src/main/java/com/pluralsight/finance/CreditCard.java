package com.pluralsight.finance;

public class CreditCard extends Account {

    public CreditCard(String name,
                      String accountNumber,
                      double balance) {

        super(name,accountNumber,balance);
    }
    public void charge(double amount) {
        setBalance(getBalance()+amount);
        setBalance(getBalance()+amount);
    }

    public void pay(double amount) {
        setBalance(getBalance()-amount);
    }

    @Override
    public double getValue() {
        //Debt reduces total net worth so return a negative a value
        return -getBalance();
    }



}
