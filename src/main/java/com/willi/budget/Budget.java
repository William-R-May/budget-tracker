package com.willi.budget;

import java.util.ArrayList;
import java.util.List;

public class Budget {
    private double balance;
    private List<Transaction> transactions;
    private double monthlyLimit;
    private double monthlyIncome;
    private List<Goal> goals;

    public Budget(double monthlyIncome, double monthlyLimit) {
        this.balance = monthlyIncome;
        this.monthlyIncome = monthlyIncome;
        this.monthlyLimit = monthlyLimit;
        this.transactions = new ArrayList<>();
        this.goals = new ArrayList<>();
    }

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
        if (transaction.getType().equalsIgnoreCase("income")) {
            balance += transaction.getAmount();
        } else {
            balance -= transaction.getAmount();
        }
    }

    public void removeTransaction(int transactionID) {
        transactions.removeIf(t -> t.getTransactionID() == transactionID);
    }

    public double calculateMonthlySpending() {
        double total = 0;
        for (Transaction t : transactions) {
            if (t.getType().equalsIgnoreCase("expense")) {
                total += t.getAmount();
            }
        }
        return total;
    }

    public void addGoal(Goal goal) { goals.add(goal); }

    public double getBalance() { return balance; }
    public double getMonthlyLimit() { return monthlyLimit; }
    public double getMonthlyIncome() { return monthlyIncome; }
    public List<Transaction> getTransactions() { return transactions; }
    public List<Goal> getGoals() { return goals; }

    @Override
    public String toString() {
        return "Balance: $" + balance + " | Monthly Income: $" + monthlyIncome +
               " | Monthly Limit: $" + monthlyLimit;
    }
}

