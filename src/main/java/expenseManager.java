package org.example;
import java.util.ArrayList;
import java.util.List;

public class expenseManager {
    private List<expense> expenses;
    private int nextId;

    public expenseManager() {
        this.expenses = new ArrayList<>();
        this.nextId = 1;
    }

    public void addExpense(String description, String category, double amount) {
        expense newExpense = new expense(nextId, description, category, amount);
        expenses.add(newExpense);
        nextId++;
        System.out.println("Added: " + newExpense);
    }

    public void viewAllExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded yet.");
            return;
        }
        System.out.println("\n--- All Expenses ---");
        expenses.forEach(System.out::println);
    }

    public void filterByCategory(String category) {
        List<expense> filtered = expenses.stream()
                .filter(e -> e.getcategory().equalsIgnoreCase(category))
                .toList();

        if (filtered.isEmpty()) {
            System.out.println("No expenses found in category: " + category);
            return;
        }
        System.out.println("\n--- Category: " + category + " ---");
        filtered.forEach(System.out::println);
    }

    public double getTotalSpending() {
        return expenses.stream()
                .mapToDouble(expense::getamount)
                .sum();
    }

    public boolean deleteExpense(int id) {
        return expenses.removeIf(e -> e.getid() == id);
    }

    public List<expense> getExpenses() {
        return expenses;
    }

    public void setExpenses(List<expense> loadedExpenses) {
        this.expenses = loadedExpenses;
        this.nextId = expenses.stream()
                .mapToInt(expense::getid)
                .max()
                .orElse(0) + 1;
    }
}
