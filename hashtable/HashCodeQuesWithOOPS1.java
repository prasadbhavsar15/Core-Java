package hashtable;

import java.util.*;

public class HashCodeQuesWithOOPS1 
{
	public static void main(String[] args) 
	{
		StudentManagent s = new StudentManagent();
//		int choice = Integer.parseInt(IO.readln("Enter No of Student"));
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter how many student :");
		int choice = sc.nextInt();
		
		for (int i =0 ; i < choice ; i++)
		{
			System.out.println("Enter student data "+(i+1));
			int studentID = sc.nextInt();
			sc.nextLine();
			String name = sc.nextLine();
			double marks = sc.nextDouble();
			s.addStudent(new Student(studentID, name, marks));
		}
		System.out.println("Enter id which student you want to display Details :");
		int id = sc.nextInt();
		s.displayStudent(id);
		
		
		
	}

}
class Student
{
	public int studentID;
	public String name ;
	public double marks;
	public Student(int studentID, String name, double marks) 
	{
		this.studentID = studentID;
		this.name = name;
		this.marks = marks;
	}
	
	@Override
	public String toString() 
	{
		return "Sudent [studentID=" + studentID + ", name=" + name + ", marks=" + marks + "]";
	}
	
}
class StudentManagent
{
	public Hashtable<Integer , Student > student = new Hashtable<Integer , Student >();
	
	public void addStudent(Student s)
	{
		student.put(s.studentID, s);
		System.out.println(s.studentID+"Student id added sucesfully..!");
		
	}
	public void displayStudent(int id )
	{
		
		if (student.containsKey(id))
		{
			System.out.println(student.get(id));
		}
		else
		{
			System.out.println("Student doesn't exist..!");
		}
		
	}
	
}
