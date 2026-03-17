package ExpenseTracker.service;

import ExpenseTracker.dao.ExpenseDAO;

public class ExpenseService {

    ExpenseDAO dao = new ExpenseDAO();

    public void addExpense(double amount, int categoryId, String date) {
        if (amount > 0) {
            dao.addExpense(amount, categoryId, date);
        } else {
            System.out.println("Invalid Amount");
        }
    }

    public void showTotalExpense() {
        dao.totalExpense();
    }
}
