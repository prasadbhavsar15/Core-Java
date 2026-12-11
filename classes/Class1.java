
package classes;

import java.util.Scanner;


// 1. Final Class : If a Class is final then we can not inherit the class . Example (final class A ...{....}

// 2. Abstract class : This class can contain both concrete and Abstract method also . Example ( abstract class A ..{...}) 

// 3. Concrete Class : Opposite of Abstract class ( Normal Class ).

// 4. POJO class : ( Plain old java Object )
	//	it is a pure data structure it contains only private variables 
	//	use getter setter method 
	//	dose not contain its won methods .
	//	This class can override Object CLass methods

// 5. singleton class : user can create only one Object ..
	//	Singleton class will allow user to create only object    Example ( you can not create morethan 1 account in instagram with same username




public class Class1 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner (System.in);
		
		Student s1 = Student.giveMeAnObject(10, 20);
		System.out.println(s1);
		
		Student s2 = Student.giveMeAnObject(30, 40);
		System.out.println(s2);
		
		Student s3 = Student.giveMeAnObject(50, 60);
		System.out.println(s3);
		
		
	}

}

class Student
{
	private int i ;
	private int j ;
	private static Student value = null;
	private Student(int i , int j)                                              
	{
		this.i = i;
		this.j = j;
	}
	public static Student giveMeAnObject(int i , int j)
	{
		if (value == null)
		{
			value = new Student(i ,j );
		}
		return value ;
	}
	@Override
	public String toString() 
	{
		return "Student [i=" + i + ", j=" + j + "]";
	}
	
	
}
