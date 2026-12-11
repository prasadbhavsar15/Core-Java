package methodProblems;

import java.util.Scanner;

public class StaticNoarguNoreturn 
{
	public static void main(String[] args) 
	{
		System.out.println("Print");
		wellcome();
		System.out.println("Print star");
		printstar();
		System.out.println("Print even");
		printeven();
	}
	public static void wellcome()
	{
		Scanner sc = new Scanner(System.in);
		String name = sc.next();
		System.out.println(name);
	}
	
	public static void printstar()
	{
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		for ( int i = 1 ;i<=num;i++)
		{
			System.out.print(" * ");
		}
		System.out.println();
	}
	public static void printeven()
	{
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		for(int i = 1;i<=num;i++)
		{
			if ( i%2==0)
			{
				System.out.print(i+" ");
			}
		}
	}
	
	
}
