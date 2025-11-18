package EmployeeService;

import java.sql.SQLException;
import java.util.List;

import EmployeeClass.Employee;
import EmployeeDAO.EmployeeDAO;

public class EmployeeService {
	private EmployeeDAO dao = new EmployeeDAO();
	
	public void addEmployee(Employee emp) throws Exception {
		int rows = dao.addEmployee(emp);
		if(rows>0)
			System.out.println("Employee added successfully");
		else
			System.out.println("Failed to add employee");
	}
	
	public void viewEmployee(int id) throws SQLException {
		Employee emp = dao.getEmployeeById(id);
		if(emp!=null)
		{
			System.out.println(emp);
		}
		else
			System.out.println("Employee not found");
	}
	
	public void viewAllEmployee() throws SQLException {
		List<Employee> list = dao.getAllEmployees();
		for(Employee e : list)
			System.out.println(e);
	}
	
	public void updateEmployee(Employee emp) throws SQLException {
		int rows = dao.updateEmployee(emp);
		if(rows > 0) {
			System.out.println("Employee updated successfully!");
		}
		else
			System.out.println("Update failed");
	}
	
	public void deleteEmployee(int id) throws SQLException {
		int rows = dao.deleteEmployee(id);
		if(rows>0)
		{
			System.out.println("Employee deleted successfully");
		}
		else
			System.out.println("Delete failed");
	}

}
