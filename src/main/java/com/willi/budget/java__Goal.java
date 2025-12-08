package com.willi.budget;

import java.time.LocalDate;

public class Goal {
    private String name;
    private double targetAmount;
    private double currentAmount;
    private LocalDate deadline;

    public Goal(String name, double targetAmount, LocalDate deadline) {
        this.name = name;
        this.targetAmount = targetAmount;
        this.deadline = deadline;
        this.currentAmount = 0.0;
    }

    public void addSavings(double amount) { currentAmount += amount; }
    public boolean isGoalReached() { return currentAmount >= targetAmount; }

    public String getName() { return name; }
    public double getTargetAmount() { return targetAmount; }
    public double getCurrentAmount() { return currentAmount; }
    public LocalDate getDeadline() { return deadline; }

    @Override
    public String toString() {
        return "Goal: " + name + " | Saved: $" + currentAmount + " / $" + targetAmount +
               " | Deadline: " + deadline;
    }
}

