package com.expense.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.expense.entity.Expense;
import com.expense.util.HibernateUtil;

public class ExpenseDAO {

    // ADD EXPENSE
    public void addExpense(Expense expense) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.persist(expense);

        tx.commit();
        session.close();

        System.out.println("Expense Added Successfully ✅");
    }

    // VIEW ALL
    public void getAllExpenses() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Expense> query = session.createQuery("from Expense", Expense.class);
        List<Expense> list = query.list();

        System.out.println("\n===== ALL EXPENSES =====");

        for (Expense e : list) {
            System.out.println(e.getExpenseId() + " | " +
                    e.getTitle() + " | " +
                    e.getAmount() + " | " +
                    e.getCategory() + " | " +
                    e.getExpenseDate());
        }

        session.close();
    }

    // UPDATE
    public void updateExpense(int id, String title, double amount, String category) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Expense e = session.get(Expense.class, id);

        if (e != null) {
            e.setTitle(title);
            e.setAmount(amount);
            e.setCategory(category);

            session.update(e);
            System.out.println("Updated Successfully ✅");
        } else {
            System.out.println("Expense Not Found ❌");
        }

        tx.commit();
        session.close();
    }

    // DELETE
    public void deleteExpense(int id) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Expense e = session.get(Expense.class, id);

        if (e != null) {
            session.delete(e);
            System.out.println("Deleted Successfully ✅");
        } else {
            System.out.println("Expense Not Found ❌");
        }

        tx.commit();
        session.close();
    }

    // SEARCH BY ID
    public void getExpenseById(int id) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Expense e = session.get(Expense.class, id);

        if (e != null) {
            System.out.println(e.getExpenseId() + " | " +
                    e.getTitle() + " | " +
                    e.getAmount() + " | " +
                    e.getCategory() + " | " +
                    e.getExpenseDate());
        } else {
            System.out.println("Not Found ❌");
        }

        session.close();
    }

    // TOTAL EXPENSE
    public void totalExpense() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Expense> list = session.createQuery("from Expense", Expense.class).list();

        double total = 0;

        for (Expense e : list) {
            total += e.getAmount();
        }

        System.out.println("Total Expense = " + total);

        session.close();
    }

    // CATEGORY WISE TOTAL
    public void categoryWiseTotal() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Expense> list = session.createQuery("from Expense", Expense.class).list();

        java.util.Map<String, Double> map = new java.util.HashMap<>();

        for (Expense e : list) {

            String category = e.getCategory();
            double amount = e.getAmount();

            map.put(category, map.getOrDefault(category, 0.0) + amount);
        }

        System.out.println("\n===== CATEGORY WISE TOTAL =====");

        for (java.util.Map.Entry<String, Double> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

        session.close();
    }

    // MONTHLY REPORT
    public void monthlyReport(int month, int year) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Expense> list = session.createQuery("from Expense", Expense.class).list();

        double total = 0;

        System.out.println("\n===== MONTHLY REPORT =====");

        for (Expense e : list) {

            java.util.Calendar cal = java.util.Calendar.getInstance();
            cal.setTime(e.getExpenseDate());

            int dbMonth = cal.get(java.util.Calendar.MONTH) + 1;
            int dbYear = cal.get(java.util.Calendar.YEAR);

            if (dbMonth == month && dbYear == year) {

                System.out.println(
                        e.getExpenseId() + " | " +
                        e.getTitle() + " | " +
                        e.getAmount() + " | " +
                        e.getCategory() + " | " +
                        e.getExpenseDate()
                );

                total += e.getAmount();
            }
        }

        System.out.println("TOTAL = " + total);

        session.close();
    }

    // SEARCH BY DATE
    public void searchByDate(java.util.Date date) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Expense> list = session.createQuery("from Expense", Expense.class).list();

        System.out.println("\n===== EXPENSES BY DATE =====");

        for (Expense e : list) {

            if (e.getExpenseDate().equals(date)) {

                System.out.println(
                        e.getExpenseId() + " | " +
                        e.getTitle() + " | " +
                        e.getAmount() + " | " +
                        e.getCategory() + " | " +
                        e.getExpenseDate()
                );
            }
        }

        session.close();
    }
}