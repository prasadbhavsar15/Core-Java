package whileloop;

import java.util.Scanner;

public class Strongnumber {

	public static void main(String[] args) 
	{
		int ld;
		Scanner sc = new Scanner(System.in);
		int num =sc.nextInt();
		int temp =num;
		int sum =0;
		while (temp>0)
		{
			//setp 1 take ld from the temp
			ld = temp%10;
			//step 2 find factorial of ld
			int factorial =1;
			for(int i=ld;i>=1;i--)
			{
				factorial = factorial*i;
			}
			//step 3 add factorial to sum
			sum=sum+ factorial ;			
			//step 4 remove ld form temp
			temp/=10;
		}
		if(sum==num)
		{
			System.out.println("Strong number");
		}
		else
		{
			System.out.println("not a Strong number");
		}
	}

}
