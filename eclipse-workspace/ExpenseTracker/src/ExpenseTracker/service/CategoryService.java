package ExpenseTracker.service;

import ExpenseTracker.dao.CategoryDAO;

public class CategoryService {

    CategoryDAO dao = new CategoryDAO();

    public void addCategory(String name) {
        if (name != null) {
            dao.addCategory(name);
        } else {
            System.out.println("Invalid Category");
        }
    }
}