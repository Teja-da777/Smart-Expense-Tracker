import java.util.*;
import java.io.*;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeParseException;

class Expense {
    private final int id;
    private final String title;
    private final String category;
    private final double amount;
    private final LocalDate date;

    public Expense(int id, String title, String category,
                   double amount, LocalDate date) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.amount = amount;
        this.date = date;
    }

    public int getId() { return id; }
    public String getCategory() { return category; }
    public double getAmount() { return amount; }
    public LocalDate getDate() { return date; }

    public void display() {
        System.out.printf("%-5d %-20s %-15s Rs. %-10.2f %s%n",
                id, title, category, amount, date);
    }

    public String toFileString() {
        return id + "|" + title + "|" + category + "|" + amount + "|" + date;
    }
}

public class ExpenseTracker {
    private static final Scanner sc = new Scanner(System.in);
    private static final List<Expense> expenses = new ArrayList<>();
    private static final String EXPENSE_FILE = "expenses.txt";
    private static final String BUDGET_FILE = "budget.txt";

    private static double monthlyBudget = 0.0;
    private static int nextId = 1;

    private static void loadExpenses() {
        File file = new File(EXPENSE_FILE);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                try {
                    String[] data = line.split("\\\\|", 5);
                    if (data.length != 5) continue;

                    int id = Integer.parseInt(data[0]);
                    String title = data[1];
                    String category = data[2];
                    double amount = Double.parseDouble(data[3]);
                    LocalDate date = LocalDate.parse(data[4]);

                    if (!Double.isFinite(amount) || amount <= 0) continue;

                    expenses.add(new Expense(id, title, category, amount, date));
                    nextId = Math.max(nextId, id + 1);
                } catch (RuntimeException e) {
                    System.out.println("Skipping invalid expense record.");
                }
            }
        } catch (IOException e) {
            System.out.println("Could not load expenses: " + e.getMessage());
        }
    }

    private static void saveExpenses() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(EXPENSE_FILE))) {
            for (Expense expense : expenses) {
                pw.println(expense.toFileString());
            }
        } catch (IOException e) {
            System.out.println("Could not save expenses: " + e.getMessage());
        }
    }

    private static void loadBudget() {
        File file = new File(BUDGET_FILE);
        if (!file.exists()) return;

        try (Scanner reader = new Scanner(file)) {
            if (reader.hasNextDouble()) {
                double value = reader.nextDouble();
                if (Double.isFinite(value) && value > 0) monthlyBudget = value;
            }
        } catch (IOException e) {
            System.out.println("Could not load budget: " + e.getMessage());
        }
    }

    private static void saveBudget() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(BUDGET_FILE))) {
            pw.println(monthlyBudget);
        } catch (IOException e) {
            System.out.println("Could not save budget: " + e.getMessage());
        }
    }

    private static String readRequiredText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = sc.nextLine().trim().replace("|", "/");
            if (!value.isEmpty()) return value;
            System.out.println("This field cannot be empty.");
        }
    }

    private static double readPositiveAmount(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double amount = Double.parseDouble(sc.nextLine().trim());
                if (Double.isFinite(amount) && amount > 0) return amount;
            } catch (NumberFormatException ignored) {
                // Show the common validation message below.
            }
            System.out.println("Enter a valid amount greater than zero.");
        }
    }

    private static LocalDate readExpenseDate() {
        while (true) {
            System.out.print("Enter date (YYYY-MM-DD): ");
            try {
                LocalDate date = LocalDate.parse(sc.nextLine().trim());
                if (date.isAfter(LocalDate.now())) {
                    System.out.println("Future dates are not allowed.");
                    continue;
                }
                return date;
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date. Use YYYY-MM-DD.");
            }
        }
    }

    private static void addExpense() {
        System.out.println("\\n--- ADD EXPENSE ---");
        String title = readRequiredText("Enter expense title: ");

        String[] categories = {
            "Food", "Travel", "Shopping", "Education",
            "Entertainment", "Others"
        };

        System.out.println("\\nCategories:");
        for (int i = 0; i < categories.length; i++) {
            System.out.println((i + 1) + ". " + categories[i]);
        }

        System.out.print("Choose category: ");
        int choice;
        try {
            choice = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid category choice.");
            return;
        }

        if (choice < 1 || choice > categories.length) {
            System.out.println("Invalid category choice.");
            return;
        }

        double amount = readPositiveAmount("Enter amount (Rs.): ");
        LocalDate date = readExpenseDate();

        expenses.add(new Expense(nextId++, title, categories[choice - 1], amount, date));
        saveExpenses();

        System.out.println("Expense added successfully.");
        checkBudget();
    }

    private static void viewExpenses() {
        System.out.println("\\n--- ALL EXPENSES ---");
        if (expenses.isEmpty()) {
            System.out.println("No expenses found.");
            return;
        }

        System.out.printf("%-5s %-20s %-15s %-15s %s%n",
                "ID", "Title", "Category", "Amount", "Date");
        for (Expense expense : expenses) expense.display();
    }

    private static void deleteExpense() {
        System.out.print("Enter expense ID to delete: ");
        try {
            int id = Integer.parseInt(sc.nextLine().trim());
            boolean removed = expenses.removeIf(e -> e.getId() == id);
            if (removed) {
                saveExpenses();
                System.out.println("Expense deleted successfully.");
            } else {
                System.out.println("Expense ID not found.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid numeric ID.");
        }
    }

    private static double getCurrentMonthTotal() {
        YearMonth currentMonth = YearMonth.now();
        double total = 0.0;
        for (Expense expense : expenses) {
            if (YearMonth.from(expense.getDate()).equals(currentMonth)) {
                total += expense.getAmount();
            }
        }
        return total;
    }

    private static void monthlyReport() {
        YearMonth currentMonth = YearMonth.now();
        double total = getCurrentMonthTotal();

        System.out.println("\\n--- MONTHLY REPORT ---");
        System.out.println("Month: " + currentMonth);
        System.out.printf("Total spending: Rs. %.2f%n", total);

        if (monthlyBudget > 0) {
            System.out.printf("Monthly budget: Rs. %.2f%n", monthlyBudget);
            System.out.printf("Remaining budget: Rs. %.2f%n", monthlyBudget - total);
        } else {
            System.out.println("No monthly budget set.");
        }

        Map<String, Double> categoryTotals = new TreeMap<>();
        for (Expense expense : expenses) {
            if (YearMonth.from(expense.getDate()).equals(currentMonth)) {
                categoryTotals.merge(expense.getCategory(),
                        expense.getAmount(), Double::sum);
            }
        }

        System.out.println("\\nCategory-wise spending:");
        if (categoryTotals.isEmpty()) {
            System.out.println("No expenses recorded this month.");
        } else {
            for (Map.Entry<String, Double> entry : categoryTotals.entrySet()) {
                System.out.printf("%-20s Rs. %.2f%n",
                        entry.getKey(), entry.getValue());
            }
        }
    }

    private static void setBudget() {
        monthlyBudget = readPositiveAmount("Enter monthly budget (Rs.): ");
        saveBudget();
        System.out.println("Monthly budget saved.");
        checkBudget();
    }

    private static void checkBudget() {
        if (monthlyBudget <= 0) {
            System.out.println("Set a monthly budget to enable budget alerts.");
            return;
        }

        double spent = getCurrentMonthTotal();
        double percentage = (spent / monthlyBudget) * 100.0;
        System.out.printf("Budget used: %.1f%%%n", percentage);

        if (spent > monthlyBudget) {
            System.out.println("ALERT: You have exceeded your monthly budget!");
        } else if (percentage >= 80.0) {
            System.out.println("WARNING: You have used at least 80% of your budget.");
        } else {
            System.out.println("Good! You are within your budget.");
        }
    }

    private static void showMenu() {
        System.out.println("\\n=================================");
        System.out.println("       SMART EXPENSE TRACKER");
        System.out.println("=================================");
        System.out.println("1. Add Expense");
        System.out.println("2. View All Expenses");
        System.out.println("3. Delete Expense");
        System.out.println("4. Monthly Report");
        System.out.println("5. Set Monthly Budget");
        System.out.println("6. Check Budget");
        System.out.println("7. Exit");
    }

    public static void main(String[] args) {
        loadExpenses();
        loadBudget();

        System.out.println("Welcome to Smart Expense Tracker!");

        while (true) {
            showMenu();
            System.out.print("\\nEnter your choice: ");
            String input = sc.nextLine().trim();

            int choice;
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number from 1 to 7.");
                continue;
            }

            switch (choice) {
                case 1: addExpense(); break;
                case 2: viewExpenses(); break;
                case 3: deleteExpense(); break;
                case 4: monthlyReport(); break;
                case 5: setBudget(); break;
                case 6: checkBudget(); break;
                case 7:
                    saveExpenses();
                    saveBudget();
                    System.out.println("Thank you for using Smart Expense Tracker!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice. Select 1 to 7.");
            }
        }
    }
}
