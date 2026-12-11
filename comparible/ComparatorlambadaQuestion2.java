package comparible;

import java.util.*;
public class ComparatorlambadaQuestion2 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		ArrayList<Employee000001> emplist = new ArrayList<Employee000001>();
		System.out.println("Enter number of employees");
		int choice = sc.nextInt();
		for ( int i =0 ; i < choice ; i++)
		{
			System.out.println("Enter ID , name , Salary");
			emplist.add(new Employee000001(sc.nextInt(), sc.next(), sc.nextDouble()));
			
		}
		Collections.sort(emplist, (o1,o2) ->(int) (o1.salary - o2.salary ));
		System.out.println("after sorting using salary");
		for (Employee000001 emp : emplist)
		{
			System.out.println(emp);
		}
		
		Collections.sort(emplist, (o1,o2) -> (o1.name.compareTo(o2.name) ));
		System.out.println("after sorting using name");
		for (Employee000001 emp : emplist)
		{
			System.out.println(emp);
		}		
	}
}
class Employee000001
{
	public int id ;
	public String name ;
	public double salary;
	public Employee000001(int id, String name, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "Employee000001 [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}
	
}
