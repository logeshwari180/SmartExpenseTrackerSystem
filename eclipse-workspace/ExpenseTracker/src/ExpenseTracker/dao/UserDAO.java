package ExpenseTracker.dao;

import java.sql.*;

public class UserDAO {

    public void addUser(String name, String email, String password) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "INSERT INTO user(name,email,password) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);

            ps.executeUpdate();
            System.out.println("User Added Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewUsers() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM user");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " " +
                    rs.getString("name") + " " +
                    rs.getString("email")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}