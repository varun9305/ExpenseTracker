import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ExpenseTrackerGUI {


static ArrayList<Expense> expenses = new ArrayList<>();

public static void main(String[] args) {

    // LOAD OLD DATA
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

    } catch (FileNotFoundException e) {
        // no file yet
    }

    JFrame frame = new JFrame("Expense Tracker");

    frame.setSize(400, 300);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setLayout(new FlowLayout());

    JButton addButton = new JButton("Add Expense");
    JButton viewButton = new JButton("View Expenses");
    JButton exitButton = new JButton("Exit");

    // ADD EXPENSE
    addButton.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {

            try {
                String amountStr = JOptionPane.showInputDialog(frame, "Enter Amount:");
                double amount = Double.parseDouble(amountStr);

                String category = JOptionPane.showInputDialog(frame, "Enter Category:");
                String date = JOptionPane.showInputDialog(frame, "Enter Date:");

                Expense exp = new Expense(amount, category, date);
                expenses.add(exp);

                JOptionPane.showMessageDialog(frame, "Expense Added!");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Invalid Input!");
            }
        }
    });

    // VIEW EXPENSES IN TABLE
    viewButton.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {

            if (expenses.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "No expenses available.");
                return;
            }

            String[] columnNames = {"Amount", "Category", "Date"};
            Object[][] data = new Object[expenses.size()][3];

            for (int i = 0; i < expenses.size(); i++) {
                data[i][0] = expenses.get(i).amount;
                data[i][1] = expenses.get(i).category;
                data[i][2] = expenses.get(i).date;
            }

            JTable table = new JTable(data, columnNames);
            JScrollPane scrollPane = new JScrollPane(table);

            JFrame tableFrame = new JFrame("All Expenses");
            tableFrame.setSize(400, 300);
            tableFrame.add(scrollPane);

            tableFrame.setVisible(true);
        }
    });

    // EXIT + SAVE
    exitButton.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {

            try {
                FileWriter writer = new FileWriter("expenses.txt");

                for (Expense exp : expenses) {
                    writer.write(exp.amount + "," + exp.category + "," + exp.date + "\n");
                }

                writer.close();

            } catch (IOException ex) {
                JOptionPane.showMessageDialog(frame, "Error saving file.");
            }

            System.exit(0);
        }
    });

    frame.add(addButton);
    frame.add(viewButton);
    frame.add(exitButton);

    frame.setVisible(true);
}


}
