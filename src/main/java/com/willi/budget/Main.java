package com.willi.budget;

/**
 * Simple launcher that delegates to the console PersonalBudgetTracker.
 * This avoids requiring JavaFX on the classpath for compilation/submission.
 */
public class Main {
    public static void main(String[] args) {
        PersonalBudgetTracker.main(args);
    }
}
