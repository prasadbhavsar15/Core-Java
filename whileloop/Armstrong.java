package whileloop;

import java.util.Scanner;

public class Armstrong {

	public static void main(String[] args) 
	{
		int ld;
		int count=0;
		double sum=0;
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		int temp = num;
		while(temp>0)
		{
			count++;
			temp = temp/10;
		}
		temp=num;
		
		for (int i = 1 ; i<=count;i++)
		{
			int product =1;
			while (temp >0)
			{
				ld = temp%10;
				product*=ld;
				sum+=product;
				temp/=10;
			}
		}
		
//		while (temp>0)
//		{
//			ld = temp%10;
//			double arm =Math.powExact(ld, count);
//			sum = sum+arm;
//			temp/=10;
//		}
		if (num==sum)
		{
			System.out.println("armstrong number");
		}
		else
		{
			System.out.println("no a armstrong number");
		}
		
		
	}

}
