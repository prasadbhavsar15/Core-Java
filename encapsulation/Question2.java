package encapsulation;

import java.util.Scanner;

public class Question2 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int id = sc.nextInt();
		sc.nextLine();
		String name = sc.nextLine();
		double salary = sc.nextDouble();
		double newsalary = sc.nextDouble();
		HRDepartment emp = new HRDepartment(id, name, salary);
		emp.setsalary(newsalary);
		emp.displayDetails();
//		System.out.println("Salary :"+emp.getsalary());
	}


}
 class Employee
{
	 private int empID;
	 private String empName;
	 private double salary;
	 public Employee(int empID, String empName, double salary) 
	 {
		this.empID = empID;
		this.empName = empName;
		this.salary = salary;
	 }
	 // Step 01 : generate getter method  to print the constraint
	 
	 public int getempID()
	 {
		 return empID;
	 }
	 public String getempName()
	 {
		 return empName;
	 }
	 public double getsalary()
	 {
		 return salary;
	 }
	 // Step 02 : setting salary using validation 
	 
	 public void setsalary(double newsalary)
	 {
		 if (newsalary < 0)
		 {
			 System.out.println("Inavlid salary");
			 
		 }
		 else
		 {
			 this.salary = newsalary;
			 System.out.println("Salary Updated Succesfully ..!");
		 }
	 }
	 public void displayDetails()
	 {
		 System.out.println("Employee Id :"+empID);
		 System.out.println("Employee name :"+empName);
		 System.out.println("Salary : "+salary);
	 }
	 	 
 }
 
 class HRDepartment extends Employee
 {
	public HRDepartment(int empID, String empName, double salary) 
	{
		super(empID, empName, salary);
	}
	 public void setsalary(double newsalary)
	 {
		 if(newsalary > 1.5*getsalary())
		 {
			 System.out.println("Increament limit excceded");
		 }
		 else
		 {
			 super.setsalary(newsalary);
		 } 
	 } 
 }