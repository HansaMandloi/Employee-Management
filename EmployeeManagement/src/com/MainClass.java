package com;

import com.controller.EmployeeController;
import com.model.EmployeeDao;
import com.view.EmployeeView;

public class MainClass {
	public static void main(String[] args) {
		EmployeeDao dao = new EmployeeDao();
		EmployeeView view = new EmployeeView();
		EmployeeController controller = new EmployeeController(dao, view);
		controller.run();
	}
}
