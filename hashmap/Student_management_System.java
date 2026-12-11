package hashmap;

import java.util.LinkedHashMap;
import java.util.Scanner;

public class Student_management_System 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		EmpManagemet em = new EmpManagemet();
		int choice =0;
		do
		{
			System.out.println("1. Add Employee");
			System.out.println("2. Search Employee");
			System.out.println("3. Update Empoloyee");
			System.out.println("4. Delete Employee");
			System.out.println("5. Display all Employee");
			System.out.println("6. Exit..");
			choice = sc.nextInt();
			
			switch (choice)
			{
				case 1 -> 
				{
					System.out.println("Enter id,name , dept,salary Amt :");
					int id = sc.nextInt();
					sc.nextLine();
					String name = sc.nextLine();
					String dept = sc.nextLine();
					double salary = sc.nextDouble();
					em.addEmployee(new Employee(id, name, dept, salary));
				}
				case 2 ->
				{
					System.out.println("Enter id to Search id :");
					int searchid= sc.nextInt();
					System.out.println(em.searchEmployee(searchid));
				}
				case 3 ->
				{
					System.out.println("Enter id for update salary of employee : ");
					int id = sc.nextInt();
					double salary = sc.nextDouble();
					System.out.println("Salary update status is "+ em.updateSalary(id, salary));
				}
				case 4 -> 
				{
					System.out.println("Enter ID for delete Employee : ");
					int id = sc.nextInt();
					em.deleteEmployee(id);
				}
				case 5 ->
				{
					em.display();
				}
				case 6->
				{
					System.out.println("Programm exit sucessfully...");
					System.exit(choice);
				}
				default -> System.out.println("Enter valid choice");
				
			}
		}
		while (choice!=6);
		
		
	}
	
	
}
class EmpManagemet
{
	LinkedHashMap<Integer, Employee> map = new LinkedHashMap<Integer, Employee>();
	public void addEmployee(Employee e)
	{
		if(!map.containsKey(e.getId()))
		{
			map.put(e.getId(), e);
			System.out.println("Employee :"+e.getName());
		}
	}
	public Employee searchEmployee(int id )
	{
		Employee emp = null;
		if(map.containsKey(id))
		{
			emp = map.get(id);
			
		}
		return emp ;
	}
	public boolean updateSalary(int id , double salary)
	{
		if (map.containsKey(id))
		{
			map.get(id).setSalary(salary);
			return true;
		}
		else
			return false;
	}
	public boolean deleteEmployee(int id )
	{
		if (map.containsKey(id))
		{
			map.remove(id);
			return true;
		}
		else return false;
	}
	public void display()
	{
		System.out.println("Employee Details");
		for (Employee emp : map.values())
		{
			System.out.println(emp);
		}
	}
}
class Employee
{
	private int id ;
	private String name ;
	private String dept;
	private double salary;
	public Employee(int id, String name, String dept, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.dept = dept;
		this.salary = salary;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDept() {
		return dept;
	}
	public void setDept(String dept) {
		this.dept = dept;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	
	@Override
	public String toString() 
	{
		return "Employee [id=" + id + ", name=" + name + ", dept=" + dept + ", salary=" + salary + "]";
	}
	
	
	
}

