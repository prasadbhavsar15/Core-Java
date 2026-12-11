package whileloop;

import java.util.Scanner;

public class ArmstrongWithoutFunc 
{

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int temp = n ;
		int count = 0;
		int ld ;
		int sum=0;
		while (temp > 0)
		{
			count++;
			temp = temp/10;
		}
		temp = n;
		for (int i= 1 ;i<=count ; i++ )
		{	
			int product =1;
			ld = temp % 10;
			for (int j =1 ;j<=count ; j++)
			{
				product *=ld;
			}
			sum+=product;
			temp/=10;
		}
		if(sum==n)
		{
			System.out.println("Armstrong");
		}
		else
		{
			System.out.println("Not ArmStrong");
		}
	}
}
