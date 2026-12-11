package inheritance;
import java.util.Scanner;
public class Question3 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your name : ");
		String name = sc.next();
		System.out.println("Enter your ID : ");
		int id = sc.nextInt();
		System.out.println("Enter your Salary : ");
		double sal = sc.nextDouble();
		System.out.println("Enter your Bonus : ");
		double bonus = sc.nextDouble();
		Bonusemployee b1 = new Bonusemployee(name, id, sal, bonus);
		b1.calculatebonus();
		b1.displaydetails();
	}
}
class Employee
{
	public String name;
	public int id ;
	public double salary;
	public Employee(String name, int id, double salary) 
	{
		this.name = name;
		this.id = id;
		this.salary = salary;
	}
	public void display()
	{
		System.out.println("Name :"+name);
		System.out.println("ID :"+id);
		System.out.println("Salary :"+salary);
	}
}
class Bonusemployee extends Employee
{
	public double bonus;

	public Bonusemployee(String name, int id, double salary, double bonus) 
	{
		super(name, id, salary);
		this.bonus = bonus;
	}
	public double calculatebonus()
	{
		return bonus+salary;
	}
	public void displaydetails()
	{
		super.display();
		System.out.println("Bonus : "+bonus);
		System.out.println("total salary : "+calculatebonus());
	}		
}