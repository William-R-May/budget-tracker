package com.willi.budget;

import java.time.LocalDate;

public class PersonalBudgetTracker {
    public static void main(String[] args) {
        Budget myBudget = new Budget(2000.0, 1500.0);

        Transaction t1 = new Transaction(1, 200.0, "Food", LocalDate.now(), "expense", "Groceries");
        Transaction t2 = new Transaction(2, 500.0, "Salary", LocalDate.now(), "income", "Bonus");
        myBudget.addTransaction(t1);
        myBudget.addTransaction(t2);

        Goal vacation = new Goal("Vacation", 1000.0, LocalDate.of(2026, 6, 1));
        vacation.addSavings(300.0);
        myBudget.addGoal(vacation);

        System.out.println("=== Budget Summary ===");
        System.out.println(myBudget);
        System.out.println("Monthly Spending: $" + myBudget.calculateMonthlySpending());

        System.out.println("\n=== Transactions ===");
        for (Transaction t : myBudget.getTransactions()) {
            System.out.println(t);
        }

        System.out.println("\n=== Goals ===");
        for (Goal g : myBudget.getGoals()) {
            System.out.println(g);
            System.out.println("Goal reached? " + g.isGoalReached());
        }
    }
}

