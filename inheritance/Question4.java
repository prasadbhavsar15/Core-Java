package inheritance;

import java.util.Scanner;

class Person
{
	public String name;
	public int age ;
	public Person(String name, int age) 
	{
		super();
		this.name = name;
		this.age = age;
	}
	public void displayDetails ()
	{
		System.out.println("Name :"+name);
		System.out.println("age :"+age);
	}	
}
class Employee1 extends Person
{
	public double salary;

	public Employee1(String name, int age, double salary) 
	{
		super(name, age);
		this.salary = salary;
	}
	public void displayDetails()
	{
		super.displayDetails();
		System.out.println("salary :"+salary);
	}
}
class Manager extends Employee1 
{
	public double bonus ;

	public Manager(String name, int age, double salary, double bonus) 
	{
		super(name, age, salary);
		this.bonus = bonus;
	}
	public void displayDetails()
	{
		super.displayDetails();
		System.out.println("Bonus : "+(bonus+salary));
	}
	
}

public class Question4 
{

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		String name = sc.nextLine();
		int age=sc.nextInt();
		double salary = sc.nextDouble();
		double bonus = sc.nextDouble();

		Manager m1 = new Manager(name, age, salary, bonus);
		m1.displayDetails();
		
		
		
	}

}
