package methodProblems;

import java.util.Scanner;

public class NsANR 
{
	public void result(int marks)
	{
		if(marks<35)
			System.out.println("fail");
		else 
			System.out.println("Pass");
	}
	public void printchar(String ch , int num)
	{
		for ( int i =1 ;i<=num ;i++)
		{
			System.out.print(ch +" ");
		}
		
	}
	
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		NsANR obj = new NsANR();
		int choice = sc.nextInt();
		if(choice == 1)
		{
			System.out.println("enter char first and after number :");
			String ch = sc.next();
			int num = sc.nextInt();
			obj.printchar(ch,num);
			
			
			
		}
		else 
		{
			int marks = sc.nextInt();
			obj.result(marks);
		}

	}

}
