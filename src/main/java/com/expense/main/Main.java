package com.expense.main;

import java.util.Date;
import java.util.Scanner;

import com.expense.dao.ExpenseDAO;
import com.expense.entity.Expense;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ExpenseDAO dao = new ExpenseDAO();

        while (true) {

            System.out.println("\n===== EXPENSE TRACKER =====");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Update Expense");
            System.out.println("4. Delete Expense");
            System.out.println("5. Search Expense");
            System.out.println("6. Total Expense");
            System.out.println("7. Monthly Report");
            System.out.println("8. Search By Date");
            System.out.println("9. Exit");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Title: ");
                    String title = sc.nextLine();

                    System.out.print("Amount: ");
                    double amount = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Category: ");
                    String category = sc.nextLine();

                    Expense e = new Expense();
                    e.setTitle(title);
                    e.setAmount(amount);
                    e.setCategory(category);
                    e.setExpenseDate(new Date());

                    dao.addExpense(e);
                    break;

                case 2:
                    dao.getAllExpenses();
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Title: ");
                    String newTitle = sc.nextLine();

                    System.out.print("New Amount: ");
                    double newAmount = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("New Category: ");
                    String newCategory = sc.nextLine();

                    dao.updateExpense(id, newTitle, newAmount, newCategory);
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    int did = sc.nextInt();
                    dao.deleteExpense(did);
                    break;

                case 5:
                    System.out.print("Enter ID: ");
                    int sid = sc.nextInt();
                    dao.getExpenseById(sid);
                    break;

                case 6:
                    dao.totalExpense();
                    break;

                case 7:
                    System.out.print("Enter month (1-12): ");
                    int month = sc.nextInt();

                    System.out.print("Enter year: ");
                    int year = sc.nextInt();

                    dao.monthlyReport(month, year);
                    break;

                case 8:
                    try {
                        System.out.print("Enter date (yyyy-mm-dd): ");
                        String d = sc.next();

                        java.text.SimpleDateFormat sdf =
                                new java.text.SimpleDateFormat("yyyy-MM-dd");

                        java.util.Date date = sdf.parse(d);

                        dao.searchByDate(date);

                    } catch (Exception ex) {
                        System.out.println("Invalid date ❌");
                    }
                    break;

                case 9:
                    System.out.println("Exit Successful");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}