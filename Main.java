import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
public static void main(String[] args) {

    ArrayList<Expense> expenses = new ArrayList<>();

    // Load previous data
    try {
        File file = new File("expenses.txt");
        Scanner fileScanner = new Scanner(file);

        while (fileScanner.hasNextLine()) {
            String line = fileScanner.nextLine();
            String[] parts = line.split(",");

            double amount = Double.parseDouble(parts[0]);
            String category = parts[1];
            String date = parts[2];

            expenses.add(new Expense(amount, category, date));
        }

        fileScanner.close();
        System.out.println("Previous expenses loaded!");

    } catch (FileNotFoundException e) {
        System.out.println("No previous data found.");
    }

    Scanner sc = new Scanner(System.in);
    boolean running = true;

    while (running) {
        System.out.println("\n===== Expense Tracker Menu =====");
        System.out.println("1. Add Expense");
        System.out.println("2. View Expenses");
        System.out.println("3. Exit");
        System.out.print("Choose an option: ");

        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {

            case 1:
                System.out.print("Enter number of expenses: ");
                int n = sc.nextInt();
                sc.nextLine();

                for (int i = 0; i < n; i++) {
                    System.out.println("\nEnter details for expense " + (i + 1));

                    System.out.print("Amount: ");
                    double amount = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Category: ");
                    String category = sc.nextLine();

                    System.out.print("Date: ");
                    String date = sc.nextLine();

                    expenses.add(new Expense(amount, category, date));
                }
                break;

            case 2:
                System.out.println("\n--- All Expenses ---");

                for (Expense e : expenses) {
                    e.display();
                }

                double total = 0;
                for (Expense e : expenses) {
                    total += e.amount;
                }

                System.out.println("\nTotal Expenses: " + total);

                // Category-wise
                System.out.println("\n--- Category-wise Spending ---");

                for (Expense e1 : expenses) {
                    double categoryTotal = 0;

                    for (Expense e2 : expenses) {
                        if (e1.category.equalsIgnoreCase(e2.category)) {
                            categoryTotal += e2.amount;
                        }
                    }

                    System.out.println(e1.category + ": " + categoryTotal);
                }
                break;

            case 3:
                // Save before exit
                try {
                    FileWriter writer = new FileWriter("expenses.txt");

                    for (Expense e : expenses) {
                        writer.write(e.amount + "," + e.category + "," + e.date + "\n");
                    }

                    writer.close();
                    System.out.println("\nExpenses saved. Exiting...");

                } catch (IOException ex) {
                    System.out.println("Error saving file.");
                }

                running = false;
                break;

            default:
                System.out.println("Invalid choice!");
        }
    }

    sc.close();
}

}