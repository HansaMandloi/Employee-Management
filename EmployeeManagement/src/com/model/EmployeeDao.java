package com.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDao {
	public Connection getConnection() {
		Connection con = null;
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/backend","root","root");
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		return con;
	}

	public void insertData(Employee em) {	
		int i = 0;
		Connection con = getConnection();
		try {
			PreparedStatement ps = con.prepareStatement("insert into employee(name,age,salary)value(?,?,?)");
			ps.setString(1, em.getName());
			ps.setInt(2, em.getAge());
			ps.setDouble(3, em.getSalary());
			
			i = ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		if(i>0) {
			System.out.println("Record Inserted Successfully");
		}
		else {
			System.out.println("Something went wrong");
		}
	}

	public void deleteRecord(int id) {
		Connection con = getConnection();
		int i = 0;
		try {
			PreparedStatement ps = con.prepareStatement("delete from employee where id = ?");
			ps.setInt(1, id);
			
			i = ps.executeUpdate();
			
					
		} catch (SQLException e) {
			e.printStackTrace();
		}
		if(i>0) {
			System.out.println("Record Deleted Successfully");
		}
		else {
			System.out.println("Something went wrong");
		}
	}

	public void updateEmployee(Employee em) {
		Connection con = getConnection();
		int i = 0;
		try {
			
			PreparedStatement ps = con.prepareStatement("update employee set name =?,age=?,salary = ? where id = ?");
			ps.setString(1, em.getName());
			ps.setInt(2, em.getAge());
			ps.setDouble(3, em.getSalary());
			ps.setInt(4, em.getId());
			
			i = ps.executeUpdate();
		} catch (SQLException e) {
		 e.printStackTrace();
		}
		if(i>0) {
			System.out.println("Record Updated Successfully");
		}
		else {
			System.out.println("Something went wrong");
		}
	}
	
	public List<Employee> getAllEmployee(){
		List<Employee> list = new ArrayList<Employee>();
		Connection con = getConnection();
		try {
			PreparedStatement ps = con.prepareStatement("Select * from employee");
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				list.add(new Employee(rs.getInt("id"),rs.getString("name"),rs.getInt("age"),rs.getDouble("salary")));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return list;
	}
}
