package com.tka.model;

public class Employee {

    int id;
    String Name;
    int age;
    double salary;
    String Department;
	public Employee(int id, String name, int age, double salary, String department) {
		super();
		this.id = id;
		Name = name;
		this.age = age;
		this.salary = salary;
		Department = department;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public String getDepartment() {
		return Department;
	}
	public void setDepartment(String department) {
		Department = department;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", Name=" + Name + ", age=" + age + ", salary=" + salary + ", Department="
				+ Department + "]";
	}
    
    
}
