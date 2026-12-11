package forloop1;

import java.util.Scanner;

public class Sumofallfactor {

	public static void main(String[] args) 
	{
		int sum=0;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter s number : ");
		int a = sc.nextInt();
		for (int i=1;i<=a;i++)
		{
			if (a%i==0)
			{
				sum=sum+i;
			}
		}
		System.out.println("Sum of the Factors is : "+sum);
	}

}
