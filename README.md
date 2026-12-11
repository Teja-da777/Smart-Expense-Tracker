# Smart Expense Tracker (Java)

A beginner-friendly console-based expense tracker built with Java.

# 💰 Smart Expense Tracker

\<p align="center">   \<b>A Java-Based Personal Expense Management System\</b> \</p>

\<p align="center">   \<img src="[https://img.shields.io/badge/Language-Java-orange?style=for-the-badge&logo=openjdk](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge\&logo=openjdk)" />   \<img src="[https://img.shields.io/badge/Version-1.0-blue?style=for-the-badge](https://img.shields.io/badge/Version-1.0-blue?style=for-the-badge)" />   \<img src="[https://img.shields.io/badge/Project-Beginner--Intermediate-green?style=for-the-badge](https://img.shields.io/badge/Project-Beginner--Intermediate-green?style=for-the-badge)" />   \<img src="[https://img.shields.io/badge/Status-Completed-success?style=for-the-badge](https://img.shields.io/badge/Status-Completed-success?style=for-the-badge)" /> \</p>

## 📌 About the Project

Smart Expense Tracker is a Java-based personal finance management application designed to help users record, manage, and monitor their daily expenses.

The application allows users to add expenses, organize spending into categories, calculate monthly expenses, set monthly budgets, and receive alerts when their spending approaches or exceeds their budget.

It uses Java Object-Oriented Programming, ArrayList, Collections, File Handling, and the Java Date and Time API.

The main goal of this project is to make personal expense management simple, organized, and efficient.

## 🎯 Project Objectives

- Track daily personal expenses.
- Organize expenses into different categories.
- Monitor monthly spending.
- Set and manage monthly budgets.
- Generate category-wise spending reports.
- Identify excessive spending through budget alerts.
- Store expense records permanently using file handling.

## ✨ Features

| Feature                | Description                                                                          |
| ---------------------- | ------------------------------------------------------------------------------------ |
| ➕ Add Expense          | Record a new expense with title, category, amount, and date.                         |
| 📋 View Expenses       | Display all saved expense records.                                                   |
| 🗑️ Delete Expense     | Remove an expense using its unique ID.                                               |
| 📂 Category Management | Organize expenses into Food, Travel, Shopping, Education, Entertainment, and Others. |
| 📊 Monthly Report      | Calculate current-month expenses.                                                    |
| 💰 Budget Management   | Set a monthly spending limit.                                                        |
| ⚠️ Smart Budget Alert  | Display warnings when 80% of the budget is used or when the budget is exceeded.      |
| 💾 Data Persistence    | Save and reload data using text files.                                               |

## 🛠️ Technologies Used

- **Programming Language:** Java
- **Concepts:** Object-Oriented Programming (OOP)
- **Collections:** ArrayList, Map, TreeMap
- **File Handling:** FileReader, FileWriter, BufferedReader, PrintWriter
- **Date Handling:** LocalDate, YearMonth
- **Exception Handling:** try-catch
- **Control Statements:** Switch, Loops, Conditional Statements
- **IDE:** Visual Studio Code

## ⚙️ How the Project Works

### Step 1: Start the Application

When the application starts, it loads previously saved expense records and the monthly budget from local text files.

### Step 2: Add Expenses

The user enters:

- Expense title
- Expense category
- Expense amount
- Expense date

The application creates an Expense object and stores it in an ArrayList.

### Step 3: Save Expense Data

The application writes expense details into `expenses.txt` using Java File Handling.

This allows the records to remain available after closing and reopening the application.

### Step 4: Manage Expenses

Users can view all recorded expenses and delete unwanted records using their unique expense ID.

### Step 5: Generate Monthly Reports

The application calculates the total expenses for the current month and displays category-wise spending.

### Step 6: Monitor the Budget

Users can set a monthly budget.

The application compares total monthly spending with the budget and generates alerts.

- Below 80%: Budget is within the safe range.
- 80% or above: Warning message.
- Above 100%: Budget exceeded alert.

## 🏗️ Project Architecture

```text
             USER
               |
               v
       EXPENSE TRACKER
               |
       +-------+-------+
       |       |       |
       v       v       v
     ADD     VIEW    DELETE
   EXPENSE  EXPENSE  EXPENSE
       |       |       |
       +-------+-------+
               |
               v
        ARRAYLIST STORAGE
               |
               v
          FILE HANDLING
               |
        +------+------+
        |             |
        v             v
   expenses.txt   budget.txt
        |
        v
   MONTHLY REPORT
        |
        v
    BUDGET ALERT
```

## 📁 Project Structure

```text
SmartExpenseTracker/
│
├── ExpenseTracker.java
│
├── README.md
│
├── run.bat
│
├── run.sh
│
├── expenses.txt
│
├── budget.txt
│
└── .gitignore
```

**File descriptions:**

- `ExpenseTracker.java` – Main Java application containing all program logic.
- `README.md` – Project documentation.
- `run.bat` – Windows execution script.
- `run.sh` – Linux/macOS execution script.
- `expenses.txt` – Stores expense records automatically.
- `budget.txt` – Stores the monthly budget automatically.
- `.gitignore` – Prevents generated files and personal data from being uploaded.

## 💻 Important Java Code Examples

### 1. Expense Class

The Expense class represents an individual expense using object-oriented programming.

```java
class Expense {
    private int id;
    private String title;
    private String category;
    private double amount;
    private LocalDate date;

    public Expense(int id, String title,
                   String category,
                   double amount,
                   LocalDate date) {

        this.id = id;
        this.title = title;
        this.category = category;
        this.amount = amount;
        this.date = date;
    }
}
```

### 2. ArrayList for Expense Storage

ArrayList dynamically stores multiple expense objects.

```java
static ArrayList<Expense> expenses =
        new ArrayList<>();
```

### 3. Adding an Expense

```java
Expense expense = new Expense(
    nextId++,
    title,
    category,
    amount,
    date
);

expenses.add(expense);
saveExpenses();
```

### 4. Monthly Expense Calculation

The application uses YearMonth to calculate spending for the current month.

```java
static double getMonthlyTotal() {

    YearMonth currentMonth = YearMonth.now();
    double total = 0;

    for (Expense e : expenses) {

        if (YearMonth.from(e.getDate())
                .equals(currentMonth)) {

            total += e.getAmount();
        }
    }

    return total;
}
```

### 5. Smart Budget Alert

```java
double spent = getMonthlyTotal();

double percentage =
    (spent / monthlyBudget) * 100;

if (spent > monthlyBudget) {

    System.out.println(
        "ALERT: Budget exceeded!"
    );

} else if (percentage >= 80) {

    System.out.println(
        "WARNING: 80% budget used!"
    );

} else {

    System.out.println(
        "You are within your budget."
    );
}
```

## 🚀 Installation and Execution

### Requirements

- Java Development Kit (JDK 17 recommended)
- Visual Studio Code or any Java IDE
- Git (optional)

### Step 1: Clone the Repository

```bash
git clone https://github.com/YOUR-USERNAME/Smart-Expense-Tracker.git
```

### Step 2: Open the Project

```bash
cd Smart-Expense-Tracker
```

### Step 3: Compile the Java Program

```bash
javac ExpenseTracker.java
```

### Step 4: Run the Application

```bash
java ExpenseTracker
```

**Windows users can also double-click `run.bat`.**

## 🖥️ Sample Application Output

```text
=================================
       SMART EXPENSE TRACKER
=================================

1. Add Expense
2. View All Expenses
3. Delete Expense
4. Monthly Report
5. Set Monthly Budget
6. Check Budget
7. Exit

Enter your choice: 1

--- ADD EXPENSE ---

Enter expense title: Lunch

Choose category: 1

Enter amount (Rs.): 150

Enter date (YYYY-MM-DD): 2026-12-11

Expense added successfully!

Budget used: 30.0%

Good! You are within your budget.
```

## 🔮 Future Enhancements

The following improvements can make this application more powerful:

- Java Swing GUI for a graphical user interface.
- MySQL database integration.
- Expense charts and visual analytics.
- Income and savings management.
- Search expenses by date and category.
- Export monthly reports to PDF or Excel.
- AI-based spending analysis and recommendations.

## 🎓 Learning Outcomes

Through this project, I practiced:

- Java Object-Oriented Programming.
- Working with ArrayList and Collections.
- File handling and data persistence.
- Exception handling.
- Date and time operations.
- Implementing real-world problem-solving logic.
- Building a menu-driven Java application.

## 👨‍💻 Author

**Your Name**

Java Developer | AI & ML Student

GitHub: [https://github.com/YOUR-USERNAME](https://github.com/YOUR-USERNAME)

---

⭐ If you find this project useful, consider giving it a star!

**Thank you for visiting my project!**


## Features
- Add, view, and delete expenses
- Categorize expenses
- Generate a current-month spending report
- Set a monthly budget
- Receive alerts at 80% budget usage and when the budget is exceeded
- Save expenses and budget locally between runs

## Requirements
- JDK 17 or later (Java 8+ should also work)
- Terminal, VS Code, IntelliJ IDEA, or Eclipse

## Run

Open a terminal in this folder and run:

```bash
javac ExpenseTracker.java
java ExpenseTracker
```

On Windows, you can also double-click `run.bat` after installing the JDK.

## Data files
The application creates these files in the working directory:
- `expenses.txt` — saved expense records
- `budget.txt` — saved monthly budget

Keep these files if you want to preserve your data. They are created automatically when you first save data.

## Notes
- Currency is displayed as Indian Rupees (Rs.).
- Expense dates must use `YYYY-MM-DD`.
- The monthly report uses the current calendar month.
- This is a local learning project; it does not encrypt the data files.
