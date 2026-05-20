package com.pluralsight;
import com.pluralsight.finance.*;
public class FinanceApplication {
    public static void main(String[] args) {
        Portfolio portfolio =
                new Portfolio(
                        "Retirement Portfolio",
                        "Pam");
        Jewelry ring =
                new Jewelry(
                        "Diamond ring",
                        5000,
                        18);
        Gold goldBar =
                new Gold(
                        "Gold Bar",
                        25);
        House house =
                new House(
                        "Family Home",
                        350000,
                        2005,
                        2400,
                        4);

        CheckingAccount checking =
                new CheckingAccount(
                        "Main Checking",
                        "CHK-100",
                        8500);

        CreditCard visa =
                new CreditCard(
                        "Visa",
                        "CC-200",
                        2300);

        checking.deposit(500);

        visa.charge(250);

        portfolio.add(ring);
        portfolio.add(goldBar);
        portfolio.add(house);
        portfolio.add(checking);
        portfolio.add(visa);


        System.out.println(
                "Portfolio Value: $" +
                        portfolio.getValue());
    }
}
