package com.willi.budget;

import java.time.LocalDate;

public class Transaction {
    private int transactionID;
    private double amount;
    private String category;
    private LocalDate date;
    private String type;   // "income" or "expense"
    private String notes;

    public Transaction(int transactionID, double amount, String category, LocalDate date, String type, String notes) {
        this.transactionID = transactionID;
        this.amount = amount;
        this.category = category;
        this.date = date;
        this.type = type;
        this.notes = notes;
    }

    public int getTransactionID() { return transactionID; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public String getCategory() { return category; }
    public LocalDate getDate() { return date; }
    public String getType() { return type; }
    public String getNotes() { return notes; }

    @Override
    public String toString() {
        return "Transaction #" + transactionID + ": " + type.toUpperCase() + " $" + amount +
               " (" + category + ") on " + date + " | Notes: " + notes;
    }
}

