package org.example;
public class expense {
    private int id;
    private String discription;
    private String category;
    private double amount;

    public expense(int id, String discription, String category, double amount) {
        this.id = id;
        this.discription = discription;
        this.category = category;
        this.amount = amount;
    }

    public int getid() {
        return id;
    }

    public String getdiscription() {
        return discription;
    }

    public String getcategory() {
        return category;
    }

    public double getamount() {
        return amount;
    }
    @Override
    public String toString() {
        return String.format("[%d] | %-15s | %-10s | %.2f", id, discription, category, amount);
    }
}
