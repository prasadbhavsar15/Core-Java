package methodProblems;

import java.util.Scanner;

public class CheckGreater 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int num1 = sc.nextInt();
		int num2 = sc.nextInt();
		System.out.println("Greater number is :"+check(num1,num2));
		
	}
	public static int check(int num1 , int num2)
	{
		if(num1>num2)
		{
			return num1;
		}
		else if(num1<num2)
		{
			return num2;
		}
		return num1;
	}
}
