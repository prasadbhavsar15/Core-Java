package forloop1;

import java.util.Scanner;

public class Fibonisys 
{

	public static void main(String[] args) 
	{
		
		Scanner sc = new Scanner (System.in);
		int num = sc.nextInt();
		int a=0;
		int b= 1;
		int sum=0;
		
		for(int i=1;i<=num;i++)
		{
			System.out.println(sum);
			a=b;
			b=sum;
			sum=(a+b);
			
		}

	}

}
