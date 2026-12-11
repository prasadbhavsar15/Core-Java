package methodProblems;

import java.util.Scanner;

public class PrintTable 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		display(num);	
	}
	public static void display(int num)
	{
		for (int i = 1 ; i<=10;i++)
		{
		  System.out.print(num *i +" ");
		}
	}
	
	

}
