package forloop1;

import java.util.Scanner;

public class CountofFactors {

	public static void main(String[] args) 
	{
		int count=0;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int a= sc.nextInt();
		for(int i=1;i<=a;i++)
		{
			if (a%i==0)
			{
				count++;
				System.out.println("the factor is : "+i);
			}
		}
		 System.out.println("the count of all factors is : "+count);

	}

}
