
package exceptionPrograms;

import java.util.Scanner;

public class StudentMarksValidationSystem 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner (System.in);
		String name = sc.next();
		int marks [] = new int [5];
		for (int i = 0 ; i < marks.length ;i++)
		{
			marks [i] = sc.nextInt();
		}
		Student s = new Student(name, marks);
		 try
		 {
			 s.calculateAVG();
			 System.out.println("name :"+name);
			 System.out.println("avg"+s.calculateAVG());
			 
		 }
		 catch (Exception e) 
		 {
			System.out.println(e.getMessage());
		}
		
	}
}

class InvalidMarksException extends Exception
{

	public InvalidMarksException(String errormessage) {
		super(errormessage);
	}
}
class Student
{
	private String name ;
	public double sum ;
	private int marks[] = new int [5];
	public Student(String name, int[] marks) 
	{
		super();
		this.name = name;
		this.marks = marks;
	}
	public String getName() 
	{
		return name;
	}
	public void setName(String name) 
	{
		this.name = name;
	}
	public int[] getMarks() 
	{
		return marks;
	}
	public void setMarks(int[] marks) 
	{
		this.marks = marks;
	}
	public double calculateAVG() throws InvalidMarksException
	{
		 for (int i = 0; i < marks.length; i++)
	        {
	            if (marks[i] < 0 || marks[i] > 100)
	            {
	                throw new InvalidMarksException("Invalid marks found");
	            }

	            sum += marks[i];
	        }

	        return sum / 5.0;
	}
	
}