package comparible;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class ComparitorUsingLambda 
{
	public static void main(String[] args) 
	{
		ArrayList<Employee0001> list = new ArrayList<Employee0001>();
		list.add(new Employee0001("Arun" , 43000, 22));
		list.add(new Employee0001("Prasad" , 53000,34));
		list.add(new Employee0001("Yash" , 40000 , 56));
		list.add(new Employee0001("Ausaf" , 73000 , 23));
		Collections.sort(list, (o1,o2) ->{
			return o1.age -o2.age;
		});
		System.out.println(list);
		
		
	}

}
//class ComparatorDemo implements Comparator<Employee001>
//{
//
//	@Override
//	public int compare(Employee001 o1, Employee001 o2) 
//	{
//		// TODO Auto-generated method stub
//		return o1.age-o2.age;
//	}	
	
//}
class Employee0001
{
	public String name ;
	public double salary;
	public int age ;
	public Employee0001(String name, double salary , int age ) {
		super();
		this.name = name;
		this.salary = salary;
		this.age = age;
	}
	@Override
	public String toString() {
		return "Employee0001 [name=" + name + ", salary=" + salary + ", age=" + age + "]";
	}
	
	
	
	
}

