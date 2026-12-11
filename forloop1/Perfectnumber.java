package forloop1;

import java.util.Scanner;

public class Perfectnumber {

	public static void main(String[] args) 
	{
		int sum = 0;
		System.out.println("Enter a number : ");
		Scanner sc =new Scanner(System.in);
		int a = sc.nextInt();
		for (int i=1;i<a;i++)
		{
			if(a%i==0)
			{
				sum+=i;
			}
			
		}
		System.out.println("Sum of the Given Factor is : "+sum);
		if (a==sum)
		{
			System.out.println("Perfect number");
		}
		else 
			System.out.println("Not a perfect number");
			

	}

}

