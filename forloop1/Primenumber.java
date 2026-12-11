package forloop1;

import java.util.Scanner;

public class Primenumber {

	public static void main(String[] args) 
	{	
		int count=0;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int a= sc.nextInt();
		for(int i=1;i<=a;i++)
		{
			if (a%1==0)
			{
				count++;
				System.out.println(i);
				
			}
		}
		if (count==2)
		{
			System.out.println("prime number");
		}
		else System.out.println("not a prime number");

	}

}
