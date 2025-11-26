import java.sql.*;
import java.util.*;

public class EmployeeDAO {

    public void addEmployee(Employee emp) {
        String query = "INSERT INTO employee VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setInt(1, emp.getId());
            pst.setString(2, emp.getName());
            pst.setString(3, emp.getRole());
            pst.setDouble(4, emp.getSalary());
            pst.executeUpdate();
            System.out.println("Employee Added Successfully!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void viewEmployees() {
        String query = "SELECT * FROM employee";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            System.out.println("\n--- Employee List ---");
            while (rs.next()) {
                System.out.println(rs.getInt(1) + " | " + rs.getString(2) + " | " 
                                   + rs.getString(3) + " | " + rs.getDouble(4));
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void updateEmployeeSalary(int id, double salary) {
        String query = "UPDATE employee SET salary=? WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setDouble(1, salary);
            pst.setInt(2, id);
            pst.executeUpdate();
            System.out.println("Salary Updated!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void deleteEmployee(int id) {
        String query = "DELETE FROM employee WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setInt(1, id);
            pst.executeUpdate();
            System.out.println("Employee Deleted!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
