package com.pluralsight.finance;

//Abstract class because don't want to create generic accounts
public abstract class Account implements Valuable {

    //Shared account fields
    private String name;
    private String accountNumber;
    private double balance;

    //Constructors
    public Account(
            String name,
            String accountNumber,
            double balance) {
        this.name=name;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    //Getters


    public String getName() {
        return name;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    //Protected so subclass can modify balance
    protected void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public double getValue() {
        return balance;
    }
}
