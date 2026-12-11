package methodProblems;

import java.util.Scanner;

public class FindAreaStatic 
{

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter a radius of circle : ");
		int radius = sc.nextInt();
		radius(radius);
		sc.close();
	}
	public static void radius(int radius)
	{
		System.out.println("Area of circle is : "+(3.14*radius*radius));
		
	}
	
}
