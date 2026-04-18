import java.util.*;
import java.io.*;

class Expense {
    String type;
    String category;
    double amount;
    String date;

    Expense(String type, String category, double amount, String date) {
        this.type = type;
        this.category = category;
        this.amount = amount;
        this.date = date;
    }

    public String toCSV() {
        return type + "," + category + "," + amount + "," + date;
    }

    public static Expense fromCSV(String line) {
        String[] parts = line.split(",");
        return new Expense(parts[0], parts[1], Double.parseDouble(parts[2]), parts[3]);
    }

    public String toString() {
        return type.toUpperCase() + " | " + category + " | ₹" + amount + " | " + date;
    }
}

public class Main {
    static ArrayList<Expense> expenses = new ArrayList<>();
    static final String FILE_NAME = "data.csv";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        loadData();

        while (true) {
            System.out.println("\n===== Expense Tracker =====");
            System.out.println("1. Add Transaction");
            System.out.println("2. View All");
            System.out.println("3. Check Balance");
            System.out.println("4. Filter by Category");
            System.out.println("5. Save & Exit");
            System.out.print("Choose: ");

            int choice;
            try {
                choice = sc.nextInt();
            } catch (Exception e) {
                System.out.println("Invalid input!");
                sc.nextLine();
                continue;
            }

            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    System.out.print("Type (income/expense): ");
                    String type = sc.nextLine();

                    System.out.print("Category: ");
                    String category = sc.nextLine();

                    System.out.print("Amount: ");
                    double amount;
                    try {
                        amount = sc.nextDouble();
                    } catch (Exception e) {
                        System.out.println("Invalid amount!");
                        sc.nextLine();
                        break;
                    }
                    sc.nextLine();

                    System.out.print("Date: ");
                    String date = sc.nextLine();

                    expenses.add(new Expense(type, category, amount, date));
                    System.out.println("Added successfully!");
                    break;

                case 2:
                    if (expenses.isEmpty()) {
                        System.out.println("No records found.");
                    } else {
                        for (Expense e : expenses) {
                            System.out.println(e);
                        }
                    }
                    break;

                case 3:
                    double balance = 0;
                    for (Expense e : expenses) {
                        if (e.type.equalsIgnoreCase("income")) {
                            balance += e.amount;
                        } else {
                            balance -= e.amount;
                        }
                    }
                    System.out.println("Balance: ₹" + balance);
                    break;

                case 4:
                    System.out.print("Enter category: ");
                    String cat = sc.nextLine();
                    boolean found = false;

                    for (Expense e : expenses) {
                        if (e.category.equalsIgnoreCase(cat)) {
                            System.out.println(e);
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("No records found.");
                    }
                    break;

                case 5:
                    saveData();
                    System.out.println("Data saved. Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void saveData() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Expense e : expenses) {
                pw.println(e.toCSV());
            }
        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }

    static void loadData() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                expenses.add(Expense.fromCSV(line));
            }
        } catch (IOException e) {
            System.out.println("No previous data found.");
        }
    }
}
