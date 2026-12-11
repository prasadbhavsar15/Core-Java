
package demo;

import java.util.Scanner;

public class Switch2 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		String result = switch(a)
		{
		case 1 -> 
		{
			System.out.println("mango");
			System.out.println("apple");
			yield "a";
		}
		case 2 -> "b";
		case 3 -> "c";
		case 4 -> "d";
		case 5 -> "e";
		default -> "Enter valid input";
		};
		System.out.println(result);
		
	}

}
