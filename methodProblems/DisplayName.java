package methodProblems;

import java.util.Scanner;

public class DisplayName 
{
	public static void display(String name )
	{
		System.out.println("Hello "+name);
	}
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		String name =sc.next();
		display(name);
		
	}
}
