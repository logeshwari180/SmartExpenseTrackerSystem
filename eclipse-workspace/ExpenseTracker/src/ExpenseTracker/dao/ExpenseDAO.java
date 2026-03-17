package ExpenseTracker.dao;

import java.sql.*;

public class ExpenseDAO {

    public void addExpense(double amount, int categoryId, String date) {
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO expense(amount,category_id,date) VALUES(?,?,?)"
            );

            ps.setDouble(1, amount);
            ps.setInt(2, categoryId);
            ps.setString(3, date);

            ps.executeUpdate();
            System.out.println("Expense Added");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewExpenses() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                "SELECT * FROM expense"
            );

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " " +
                    rs.getDouble("amount") + " " +
                    rs.getInt("category_id") + " " +
                    rs.getString("date")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void totalExpense() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                "SELECT SUM(amount) AS total FROM expense"
            );

            if (rs.next()) {
                System.out.println("Total Expense: " + rs.getDouble("total"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
