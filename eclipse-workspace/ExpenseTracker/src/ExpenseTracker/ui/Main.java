package ExpenseTracker.ui;

import java.util.Scanner;

import ExpenseTracker.dao.CategoryDAO;
import ExpenseTracker.dao.ExpenseDAO;
import ExpenseTracker.dao.UserDAO;
import ExpenseTracker.service.CategoryService;
import ExpenseTracker.service.ExpenseService;
import ExpenseTracker.service.UserService;


public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserService userService = new UserService();
        CategoryService categoryService = new CategoryService();
        ExpenseService expenseService = new ExpenseService();

        UserDAO userDAO = new UserDAO();
        CategoryDAO categoryDAO = new CategoryDAO();
        ExpenseDAO expenseDAO = new ExpenseDAO();

        while (true) {

            System.out.println("\n1. Add User");
            System.out.println("2. View Users");
            System.out.println("3. Add Category");
            System.out.println("4. View Categories");
            System.out.println("5. Add Expense");
            System.out.println("6. View Expenses");
            System.out.println("7. Total Expense");
            System.out.println("8. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Name: ");
                    String name = sc.next();
                    System.out.print("Email: ");
                    String email = sc.next();
                    System.out.print("Password: ");
                    String pass = sc.next();

                    userService.registerUser(name, email, pass);
                    break;

                case 2:
                    userDAO.viewUsers();
                    break;

                case 3:
                    System.out.print("Category Name: ");
                    String cname = sc.next();
                    categoryService.addCategory(cname);
                    break;

                case 4:
                    categoryDAO.viewCategories();
                    break;

                case 5:
                    System.out.print("Amount: ");
                    double amount = sc.nextDouble();
                    System.out.print("Category ID: ");
                    int cid = sc.nextInt();
                    System.out.print("Date (YYYY-MM-DD): ");
                    String date = sc.next();

                    expenseService.addExpense(amount, cid, date);
                    break;

                case 6:
                    expenseDAO.viewExpenses();
                    break;

                case 7:
                    expenseService.showTotalExpense();
                    break;

                case 8:
                    System.exit(0);
            }
        }
    }
}