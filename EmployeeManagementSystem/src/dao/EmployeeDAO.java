package dao;
import util.DBConnection;
import model.Employee;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class EmployeeDAO {
	 public void addEmployee(Employee emp) {
	        try {
	            Connection con = DBConnection.getConnection();
	            String query = "INSERT INTO employee VALUES (?, ?, ?, ?)";
	            PreparedStatement ps = con.prepareStatement(query);

	            ps.setInt(1, emp.getEmpId());
	            ps.setString(2, emp.getName());
	            ps.setString(3, emp.getDepartment());
	            ps.setDouble(4, emp.getSalary());

	            ps.executeUpdate();
	            System.out.println("Employee Added Successfully");

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    // View Employees
	    public void viewEmployees() {
	        try {
	            Connection con = DBConnection.getConnection();
	            String query = "SELECT * FROM employee";
	            PreparedStatement ps = con.prepareStatement(query);
	            ResultSet rs = ps.executeQuery();

	            while (rs.next()) {
	                System.out.println(
	                        rs.getInt("emp_id") + " " +
	                        rs.getString("name") + " " +
	                        rs.getString("department") + " " +
	                        rs.getDouble("salary")
	                );
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

}
