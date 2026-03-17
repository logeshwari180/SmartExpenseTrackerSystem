package ExpenseTracker.service;

import ExpenseTracker.dao.UserDAO;

public class UserService {

    UserDAO dao = new UserDAO();

    public void registerUser(String name, String email, String password) {
        if (name != null && email != null) {
            dao.addUser(name, email, password);
        } else {
            System.out.println("Invalid User Data");
        }
    }
}