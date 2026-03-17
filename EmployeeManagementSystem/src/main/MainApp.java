package main;
import dao.EmployeeDAO;
import model.Employee;

public class MainApp {

	public static void main(String[] args) {
		 EmployeeDAO dao = new EmployeeDAO();

	        // Insert Employees
	        Employee e1 = new Employee(101, "Arun", "HR", 30000);
	        Employee e2 = new Employee(102, "Meena", "IT", 45000);

	        dao.addEmployee(e1);
	        dao.addEmployee(e2);

	        // View Employees
	        System.out.println("\nEmployee Records:");
	        dao.viewEmployees();

	}

}
