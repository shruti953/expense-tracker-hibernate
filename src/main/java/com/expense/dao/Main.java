package com.expense.dao;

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
        	System.out.println("5. Search By Date");
        	System.out.println("6. Total Expense");
        	System.out.println("7. Monthly Report");
        	System.out.println("8. Search By Date");
        	System.out.println("9. Exit");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                System.out.print("Enter Title: ");
                String title = sc.nextLine();

                System.out.print("Enter Amount: ");
                double amount = sc.nextDouble();
                sc.nextLine();

                System.out.print("Enter Category: ");
                String category = sc.nextLine();

                Expense expense = new Expense();
                expense.setTitle(title);
                expense.setAmount(amount);
                expense.setCategory(category);
                expense.setExpenseDate(new Date());

                dao.addExpense(expense);

            } 
            else if (choice == 2) {

                dao.getAllExpenses();

            } 
            else if (choice == 3) {

                System.out.println("Exit Successful");
                break;

            } 
            else {

                System.out.println("Invalid Choice");
            }
        }

        sc.close();
    }
}