package com.controller;

import java.util.List;

import com.model.Employee;
import com.model.EmployeeDao;
import com.view.EmployeeView;

public class EmployeeController {
	

	private EmployeeDao dao;
	private EmployeeView view;
	
	public EmployeeController(EmployeeDao dao, EmployeeView view) {
		this.dao = dao;
		this.view = view;
	}
	
	public void run() {
		while(true) {
			int choice = view.showmenu();
			switch(choice) {
			case 1:{
				String name = view.getUserName();
				int age = view.getUserAge();
				double salary = view.getUserSalary();
				Employee em = new Employee(name,age,salary);
				dao.insertData(em);
			}
				break;
			case 2:{
				int id = view.getUserId();
				dao.deleteRecord(id);
				}
				break;
			case 3:{
				int id = view.getUserId();
				String name = view.getUserName();
				int age = view.getUserAge();
				double salary = view.getUserSalary();
				Employee em = new Employee(id, name, age, salary);
				dao.updateEmployee(em);
			}
				break;
			case 4:
				List<Employee> list = dao.getAllEmployee();
				for(Employee em : list) {
					System.out.println(em.getId()+"      "+em.getName()+"       "+em.getAge()+"        "+em.getSalary());
				}
				break;
			case 5:
				return;
		
				default:
					System.out.println("Invalid number");
			}
	}
	}

}
