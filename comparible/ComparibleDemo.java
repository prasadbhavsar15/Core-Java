package comparible;

import java.util.ArrayList;
import java.util.Collections;

public class ComparibleDemo 
{
	public static void main(String[] args) 
	{
		ArrayList<Employee1> list = new ArrayList<Employee1>();
		list.add(new Employee1("Arun" , 43000, 22));
		list.add(new Employee1("Prasad" , 53000,34));
		list.add(new Employee1("Yash" , 40000 , 56));
		list.add(new Employee1("Ausaf" , 73000 , 23));
		Collections.sort(list);
		System.out.println(list);
		
		
	}

}
class Employee1 implements Comparable<Employee1>
{
	public String name ;
	public double salary;
	public int age ;
	public Employee1(String name, double salary , int age ) {
		super();
		this.name = name;
		this.salary = salary;
		this.age = age;
	}
	
	@Override
	public String toString() {
		return "Employee1 [name=" + name + ", salary=" + salary + "]";
	}

	@Override
	public int compareTo(Employee1 o) 
	{
		return (int) (this.salary-o.salary);   // sort increasing order
//		return (int)(o.salary-this.salary);  //sort decreament order
	}
	
}
