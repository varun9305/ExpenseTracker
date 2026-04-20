public class Expense {
    double amount;
    String category;
    String date;

    // Constructor
    public Expense(double amount, String category, String date) {
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    // Method to display expense
    public void display() {
        System.out.println("Amount: " + amount);
        System.out.println("Category: " + category);
        System.out.println("Date: " + date);
        System.out.println("----------------------");
    }
}