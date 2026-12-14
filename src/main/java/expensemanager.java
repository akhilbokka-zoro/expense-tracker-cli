package org.example;
import java.util.ArrayList;
import java.util.List;

public class ExpenseManager {
    private List<Expense> expenses;
    private int nextId;

    public ExpenseManager() {
        this.expenses = new ArrayList<>();
        this.nextId = 1;
    }

    public void addExpense(String description, String category, double amount) {
        Expense newExpense = new Expense(nextId, description, category, amount);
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
        List<Expense> filtered = expenses.stream()
                .filter(e -> e.getCategory().equalsIgnoreCase(category))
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
                .mapToDouble(Expense::getAmount)
                .sum();
    }

    public boolean deleteExpense(int id) {
        return expenses.removeIf(e -> e.getId() == id);
    }

    public List<Expense> getExpenses() {
        return expenses;
    }

    public void setExpenses(List<Expense> loadedExpenses) {
        this.expenses = loadedExpenses;
        this.nextId = expenses.stream()
                .mapToInt(Expense::getId)
                .max()
                .orElse(0) + 1;
    }
}
