package demo;

import java.util.Scanner;

public class LargestAmongThree 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner (System.in);
		int student1=sc.nextInt();
		int	student2=sc.nextInt();
		int	student3=sc.nextInt();
		int marks =(student1>student2&&student1>student3)?student1:(student2>student3)?student2:student3;
		System.out.println(marks);
		
	}

}