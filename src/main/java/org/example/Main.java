package org.example;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        expenseManager manager = new expenseManager();
        storageservice storage = new storageservice();

        // Load any previously saved expenses from expenses.json when the app starts
        manager.setExpenses(storage.loadExpenses());

        boolean running = true;
        System.out.println("Welcome to your CLI Expense Tracker!");

        while (running) {
            System.out.println("\n=== EXPENSE TRACKER ===");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Filter by Category");
            System.out.println("4. View Total Spending");
            System.out.println("5. Delete Expense");
            System.out.println("6. Save & Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter description (e.g., Lunch): ");
                    String desc = scanner.nextLine();

                    System.out.print("Enter category (e.g., Food, Travel): ");
                    String category = scanner.nextLine();

                    System.out.print("Enter amount: ");
                    try {
                        double amount = Double.parseDouble(scanner.nextLine());
                        if (amount < 0) {
                            System.out.println("Amount cannot be negative.");
                        } else {
                            manager.addExpense(desc, category, amount);
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid amount. Please enter a valid number.");
                    }
                    break;

                case "2":
                    manager.viewAllExpenses();
                    break;

                case "3":
                    System.out.print("Enter category to filter by: ");
                    String filterCat = scanner.nextLine();
                    manager.filterByCategory(filterCat);
                    break;

                case "4":
                    System.out.printf("Total Spending: $%.2f%n", manager.getTotalSpending());
                    break;

                case "5":
                    System.out.print("Enter Expense ID to delete: ");
                    try {
                        int id = Integer.parseInt(scanner.nextLine());
                        if (manager.deleteExpense(id)) {
                            System.out.println("Expense #" + id + " deleted.");
                        } else {
                            System.out.println("Expense ID not found.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID. Please enter a whole number.");
                    }
                    break;

                case "6":
                    storage.saveExpenses(manager.getExpenses());
                    running = false;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Please enter a number from 1 to 6.");
            }
        }
        scanner.close();
    }
}
