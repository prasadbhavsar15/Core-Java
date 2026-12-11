package demo;

import java.util.Scanner;

public class ReadingStringData 
{
	public static void main(String[] args) 
	{
		
		Scanner sc =new Scanner(System.in);
		System.out.print("Enter the Age : ");
		int age = sc.nextInt();
		System.out.print("Enter the name : ");
		sc.nextLine();
		String name = sc.nextLine();
		System.out.println("Age is : "+age);
		System.out.println("Given name is :"+name);
		sc.close();
	}

}
