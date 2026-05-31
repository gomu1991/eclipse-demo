package org.emp;

public class Employee {
public void empId() {
	System.out.println("Employee Id");
}
public void empName() {
	System.out.println("Employee Name");
	
}
public void empDob() {
	System.out.println("Employee DOB");
}
public void empPhone() {
	System.out.println("Employee Phone");

}
public void empEmail() {
	System.out.println("Employee Email");
}
public void empAddress() {

System.out.println("Employee Address");
}
public static void main(String[] args) {
	Employee emp=new Employee();
	emp.empId();
	emp.empName();
	emp.empDob();
	emp.empPhone();
	emp.empEmail();
	emp.empAddress();
}
}
