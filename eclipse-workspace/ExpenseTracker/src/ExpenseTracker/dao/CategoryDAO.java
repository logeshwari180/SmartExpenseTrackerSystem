package ExpenseTracker.dao;

import java.sql.*;

public class CategoryDAO {

    public void addCategory(String name) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO category(name) VALUES(?)"
            );

            ps.setString(1, name);
            ps.executeUpdate();

            System.out.println("Category Added");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewCategories() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM category");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " " +
                    rs.getString("name")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}