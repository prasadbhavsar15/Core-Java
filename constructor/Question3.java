package constructor;

import java.util.Scanner;

public class Question3 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner (System.in);
		String name = sc.next();
		int marks1 = sc.nextInt();
		int marks2 = sc.nextInt();
		int marks3 = sc.nextInt();
		Student12 s1 = new Student12(name ,marks1 , marks2 , marks3);
		s1.calculateTotal();
		s1.calculaeavg();
		s1.display();
		sc.close();
		
		
	}

}
class Student12
{
	public String name;
	public int marks1;
	public int marks2;
	public int marks3;
	
	public Student12(String name, int marks1, int marks2, int marks3)
	{
		this.name = name;
		this.marks1 = marks1;
		this.marks2 = marks2;
		this.marks3 = marks3;
	}
	public int calculateTotal()
	{
		int result = marks1+marks2+marks3;
		return result;
	}
	public double calculaeavg()
	{
		double avg  = calculateTotal()/3.0;
		return avg;
	}
	public void display ()
	{
		System.out.println("name of the student : "+name);
		System.out.println(" marks 1 :"+marks1);
		System.out.println(" marks 2 :"+marks2);
		System.out.println(" marks 3 :"+marks3);
		System.out.println(" result :"+ calculateTotal());
		System.out.println("percentage : "+calculaeavg());
	}
}