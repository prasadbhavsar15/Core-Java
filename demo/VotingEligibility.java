package demo;

import java.util.Scanner;

public class VotingEligibility 
{
	public static void main(String[] args) 
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter your age :");
		int a= sc.nextInt();
		if(a<18)
		{
			System.out.println("Sorry You Are Not Eligible For Voting...");
		}
		else
		{
			System.out.println("You Are Eliible For Voting...");
		}
		
	}

}
