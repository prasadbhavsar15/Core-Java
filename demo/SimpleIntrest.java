package demo;

import java.util.Scanner;

public class SimpleIntrest 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the principle ammount : ");
		int principle = sc.nextInt();
		System.out.println("Enter time in months : ");
		int months = sc.nextInt();
		System.out.println("Enter the rate of intrest : ");
		int intrest = sc.nextInt();
		double result = (principle*months*intrest)/100;
		System.out.println("the rate f intrest is : "+result);
		sc.close();
	}

}
