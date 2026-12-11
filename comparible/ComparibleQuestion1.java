package comparible;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class ComparibleQuestion1 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number of Student :");
		int choice = sc.nextInt();
		ArrayList<Student01> listOfStudent = new ArrayList<Student01>();
		for ( int i = 0 ; i< choice ; i++)
		{
			System.out.print("Enter Roll Number :"); int roll =sc.nextInt();
			System.out.print("Enter name  :"); String name =sc.next();
			System.out.print("Enter marks :"); int marks =sc.nextInt();
			listOfStudent.add(new Student01(roll, name, marks));
		}
		Collections.sort(listOfStudent);
		for (Student01 stud : listOfStudent)
		{
		System.out.println(stud);
		}
		
		
		
	}
}

class Student01 implements Comparable<Student01>  
{
	public int rollnum;
	public String name ;
	public double marks ;
	@Override
	public String toString() 
	{
		return "ComparibleQuestion1 [rollnum=" + rollnum + ", name=" + name + ", marks=" + marks + "]";
	}
	public Student01(int rollnum, String name, double marks) 
	{
		super();
		this.rollnum = rollnum;
		this.name = name;
		this.marks = marks;
	}
	@Override
	public int compareTo(Student01 o) {
		// TODO Auto-generated method stub
		return (int) (this.marks -o.marks);
	}
	
	
}
