import java.util.ArrayList;
import java.io.FileWriter;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class BudgetManager {

    private ArrayList<Transaction> transactions;

    public BudgetManager() {
        transactions = new ArrayList<>();
    }

    public void addTransaction(Transaction t) {
        transactions.add(t);
    }

    public void viewTransactions() {

        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }

        System.out.println("Date | Type | Category | Amount | Description");

        for (Transaction t : transactions) {
            System.out.println(
                t.getDate() + " | " +
                t.getType() + " | " +
                t.getCategory() + " | $" +
                t.getAmount() + " | " +
                t.getDescription()
            );
        }
    }

    public double getTotalIncome() {
        double total = 0;

        for (Transaction t : transactions) {
            if (t.getType().equals("Income")) {
                total += t.getAmount();
            }
        }

        return total;
    }

    public double getTotalExpenses() {
        double total = 0;

        for (Transaction t : transactions) {
            if (t.getType().equals("Expense")) {
                total += t.getAmount();
            }
        }

        return total;
    }

    public double getBalance() {
        return getTotalIncome() - getTotalExpenses();
    }

    //SAVE
    public void saveToFile(String filename) {
        try {
            FileWriter writer = new FileWriter(filename);

            for (Transaction t : transactions) {
                writer.write(
                    t.getAmount() + "," +
                    t.getType() + "," +
                    t.getCategory() + "," +
                    t.getDescription() + "," +
                    t.getDate() + "\n"
                );
            }

            writer.close();
            System.out.println("Data saved!");

        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }

    //LOAD
    public void loadFromFile(String filename) {
        try {
            File file = new File(filename);
            Scanner fileScanner = new Scanner(file);

            transactions.clear();

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] parts = line.split(",");

                double amount = Double.parseDouble(parts[0]);
                String type = parts[1];
                String category = parts[2];
                String description = parts[3];
                String date = parts[4];

                Transaction t = new Transaction(amount, type, category, description, date);
                transactions.add(t);
            }

            fileScanner.close();
            System.out.println("Data loaded!");

        } catch (IOException e) {
            System.out.println("Error loading file.");
        }
    }
}
