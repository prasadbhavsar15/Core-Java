package demo;

import java.util.Scanner;

public class SwitchCase 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int a=sc.nextInt();
		
		switch(a)
		{
			case 1 : System.out.println("A");
			break;
			case 2 : System.out.println("B");
			break;
			case 3 : System.out.println("C");
			break;
			case 4 : System.out.println("D");
			break;
			case 5 : System.out.println("E");
			break;
			case 6 : System.out.println("F");
			break;
			default : System.out.println("hello");
		}
		
	}
}

