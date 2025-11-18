package EmployeeDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import DBConnection.DBConnection;
import EmployeeClass.Employee;

public class EmployeeDAO {
	public int addEmployee(Employee emp) throws Exception {
		int rows = 0;
		String sql = "Insert into employee(id, name, salary) Values (?,?,?)";
		Connection con = DBConnection.getConnection();
		PreparedStatement ps = con.prepareStatement(sql);
		ps.setInt(1, emp.getId());
		ps.setString(2, emp.getName());
		ps.setDouble(3, emp.getSalary());
		rows = ps.executeUpdate();
		return rows;
	}

	public Employee getEmployeeById(int id) throws SQLException {
		Employee emp = null;
		String sql = "select * from employee where id=?";
		Connection con = DBConnection.getConnection();
		PreparedStatement ps = con.prepareStatement(sql);
		ps.setInt(1, id);
		ResultSet rs = ps.executeQuery();
		if (rs.next()) {
			emp = new Employee(rs.getInt("id"), rs.getString("name"), rs.getDouble("salary"));
		}
		return emp;
	}

	public int updateEmployee(Employee emp) throws SQLException {
		int rows = 0;
		String sql = "update employee set name=?, salary=? where id=?";
		Connection con = DBConnection.getConnection();
		PreparedStatement ps = con.prepareStatement(sql);
		ps.setString(1, emp.getName());
		ps.setDouble(2, emp.getSalary());
		ps.setInt(3, emp.getId());
		rows = ps.executeUpdate();

		return rows;
	}

	public List<Employee> getAllEmployees() throws SQLException {

		java.util.List<Employee> list = new ArrayList<>();
		String sql = "select * from employee";
		Connection con = DBConnection.getConnection();
		Statement st = con.createStatement();
		ResultSet rs = st.executeQuery(sql);
		while (rs.next()) {
			Employee emp = new Employee(rs.getInt("id"), rs.getString("name"), rs.getDouble("salary"));
			list.add(emp);
		}

		return list;
	}

	public int deleteEmployee(int id) throws SQLException {

		int rows = 0;
		String sql = "Delete from employee where id=?";
		Connection con = DBConnection.getConnection();
		PreparedStatement ps = con.prepareStatement(sql);
		ps.setInt(1, id);
		rows = ps.executeUpdate();

		return rows;
	}

}
