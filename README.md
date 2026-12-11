# Smart Expense Tracker (Java)

A beginner-friendly console-based expense tracker built with Java.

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
