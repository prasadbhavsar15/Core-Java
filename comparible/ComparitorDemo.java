package comparible;


import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class ComparitorDemo 
{
	public static void main(String[] args) 
	{
		ArrayList<Employee001> list = new ArrayList<Employee001>();
		list.add(new Employee001("Arun" , 43000, 22));
		list.add(new Employee001("Prasad" , 53000,34));
		list.add(new Employee001("Yash" , 40000 , 56));
		list.add(new Employee001("Ausaf" , 73000 , 23));
		Collections.sort(list, new ComparatorDemo());
		System.out.println(list);
		
		
	}

}
class ComparatorDemo implements Comparator<Employee001>
{

	@Override
	public int compare(Employee001 o1, Employee001 o2) 
	{
		// TODO Auto-generated method stub
		return o1.age-o2.age;
	}	
	
}
class Employee001
{
	public String name ;
	public double salary;
	public int age ;
	public Employee001(String name, double salary , int age ) {
		super();
		this.name = name;
		this.salary = salary;
		this.age = age;
	}
	
	@Override
	public String toString() {
		return "Employee1 [name=" + name + ", salary=" + salary + "]";
	}

	
	
}

