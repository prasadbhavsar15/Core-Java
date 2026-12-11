package vector;
import java.util.*;

public class VEctorQuestion3 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		Vector<Employee> v = new Vector<Employee>();
		System.out.println("Enter how many employee");
		int choice = sc.nextInt();
		for (int i = 0 ; i < choice ; i++)
		{
			System.out.println("Enter "+(i+1)+"Employee Details : ID , name ,Salary : ");
			v.add(new Employee(sc.nextInt(), sc.next(), sc.nextDouble()));
		}
		for(Employee e : v)
		{
			e.displaydetails();
			System.out.println();
		}
	}
}
class Employee
{
	public int empID; public String empName; public double basicSalary;
	
	public Employee(int empID, String empName, double basicSalary) 
	{
		super();
		this.empID = empID;
		this.empName = empName;
		this.basicSalary = basicSalary;
	}
	
	public double calculatesalary()
	{
		return basicSalary+(basicSalary*10/100);
	}
	public void displaydetails ()
	{
		System.out.println("Emp id : "+empID);
		System.out.println("NAme : "+empName);
		System.out.println("Basic salary  "+basicSalary);
		System.out.println("After increamenting : "+calculatesalary());
		
	}
}
