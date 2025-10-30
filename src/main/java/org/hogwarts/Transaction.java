package org.hogwarts;

public class Transaction {

    private double amount;
    private String description;
    private boolean isExpenses;


    public Transaction(double amount, String description, boolean isExpenses){
        this.amount = amount;
        this.description = description;
        this.isExpenses = isExpenses;
    }

    public double getAmount(){

        return amount;
    }

    public boolean getIsExpenses(){

        return isExpenses;
    }
}
