package org.example;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class StorageService {
    // The name of the file on your laptop where expenses will be saved
    private static final String FILE_NAME = "expenses.json";
    // The Gson object that converts Java objects <-> JSON text
    private final Gson gson;

    // Constructor: sets up Gson with "PrettyPrinting" so the JSON file is neatly formatted for humans to read
    public StorageService() {
        this.gson = new GsonBuilder().setPrettyPrinting().create();
    }

    // 1. Saves your list of expenses into expenses.json on your hard drive
    public void saveExpenses(List<Expense> expenses) {
        // try-with-resources: opens FileWriter and automatically closes it when finished
        try (FileWriter writer = new FileWriter(FILE_NAME)) {
            // Converts the Java List<Expense> into JSON text and writes it into the file
            gson.toJson(expenses, writer);
            System.out.println("Expenses saved to " + FILE_NAME);
        } catch (IOException e) {
            // Runs if anything goes wrong while writing the file (like a permission or disk error)
            System.out.println("Error saving expenses: " + e.getMessage());
        }
    }

    // 2. Loads saved expenses from expenses.json when the program starts up
    public List<Expense> loadExpenses() {
        File file = new File(FILE_NAME);
        // Guard clause: if running the app for the very first time, the file won't exist yet—return an empty list
        if (!file.exists()) {
            return new ArrayList<>();
        }

        // try-with-resources: opens FileReader and automatically closes it when finished
        try (FileReader reader = new FileReader(file)) {
            // Tells Gson specifically to rebuild a List<Expense> (instead of a single Expense)
            Type listType = new TypeToken<ArrayList<Expense>>() {}.getType();
            List<Expense> loaded = gson.fromJson(reader, listType);

            // Return the loaded list, or an empty list if the file happened to be blank
            return (loaded != null) ? loaded : new ArrayList<>();
        } catch (IOException e) {
            // Runs if something goes wrong while reading the file
            System.out.println("Error loading expenses: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}