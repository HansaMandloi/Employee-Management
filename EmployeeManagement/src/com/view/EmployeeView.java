package com.view;

import java.util.Scanner;

public class EmployeeView {
	Scanner sc = new Scanner(System.in);

	public int showmenu() {
		
		System.out.println("Enter 1 for Insert ");
		System.out.println("Enter 2 for Delete ");
		System.out.println("Enter 3 for Update ");
		System.out.println("Enter 4 for Display All ");
		System.out.println("Enter 5 for Exit.... ");
		System.out.println("----------------------------");
		return sc.nextInt();
	}
	
	public int getUserId() {
		System.out.println("Enter Id : ");
		return sc.nextInt();
	}
	public String getUserName() {
		System.out.println("Enter Name : ");
		sc.nextLine();
		return sc.nextLine();
		
	}
	public int getUserAge() {
		System.out.println("Enter Age : ");
		return sc.nextInt();
	}
	public double getUserSalary() {
		System.out.println("Enter Salary : ");
		return sc.nextDouble();
	}
}
