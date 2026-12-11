package methodProblems;

import java.util.Scanner;

public class Add 
{
	public static int addnumbers(int a,int b)
	{
		return a+b;
	}
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a two number one by one :");
		int a = sc.nextInt();
		int b = sc.nextInt();
		System.out.println("The Sum of Two Number is : "+addnumbers(a, b));
		sc.close();		
	}

}
