package com.pluralsight.finance;

public class CheckingAccount extends Account {

    //Constructor

    public CheckingAccount (
            String name,
            String accountNumber,
            double balance) {

        super(name, accountNumber, balance);
    }

    //adding money to the account
    public void deposit(double amount) {
        //increase balance
        setBalance(getBalance() + amount);
    }


    //Removing money from account
    public void withdraw(double amount) {
        setBalance(getBalance()-amount);
    }
    @Override
    public double getValue() {
        return getBalance();
    }
}
