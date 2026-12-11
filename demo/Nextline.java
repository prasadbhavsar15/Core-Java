package demo;

import java.util.Scanner;

public class Nextline 
{
	public static void main(String[] args) 
	{		
	
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your age : ");
		int a=sc.nextInt();
		sc.nextLine();
		System.out.println("Enter a name : ");
		String name = sc.nextLine();
		System.out.println("Age is : "+a);
		System.out.println("your name is : "+name);
		sc.close();
	}

	
}
