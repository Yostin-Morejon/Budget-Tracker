import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        BudgetManager manager = new BudgetManager();

        int choice = 0;

        while (choice != 7) {

            System.out.println("\n1. Add Income");
            System.out.println("2. Add Expense");
            System.out.println("3. View Transactions");
            System.out.println("4. View Balance");
            System.out.println("5. Save Data");
            System.out.println("6. Load Data");
            System.out.println("7. Exit");

            choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {

                System.out.print("Amount: ");
                double amount = scanner.nextDouble();
                scanner.nextLine();

                System.out.print("Description: ");
                String description = scanner.nextLine();

                System.out.print("Date: ");
                String date = scanner.nextLine();

                Transaction t = new Transaction(amount, "Income", "N/A", description, date);
                manager.addTransaction(t);

            } else if (choice == 2) {

                System.out.print("Amount: ");
                double amount = scanner.nextDouble();
                scanner.nextLine();

                System.out.print("Category: ");
                String category = scanner.nextLine();

                System.out.print("Description: ");
                String description = scanner.nextLine();

                System.out.print("Date: ");
                String date = scanner.nextLine();

                Transaction t = new Transaction(amount, "Expense", category, description, date);
                manager.addTransaction(t);

            } else if (choice == 3) {
                manager.viewTransactions();

            } else if (choice == 4) {
                System.out.println("Balance: $" + manager.getBalance());

            } else if (choice == 5) {
                manager.saveToFile("budget.txt");

            } else if (choice == 6) {
                manager.loadFromFile("budget.txt");
            }
        }

        scanner.close();
    }
}