package demo;

import java.util.Scanner;

public class Absolutevalues 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number : ");
		//int a = sc.nextInt();
		int a=Integer.parseInt(IO.readln());
		
		if (a<0)
		{
			a=a*-1;
			
		}
		System.out.println("Absolute value is : "+a);
	}

}
