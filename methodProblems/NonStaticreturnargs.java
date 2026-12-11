package methodProblems;

import java.util.Scanner;

public class NonStaticreturnargs 
{
	
	public int multiply(int a,int b)
	{
		return a*b;
	}
	public int palindrome(int a)
	{
		int product =0;
		while (a>0)
		{
			product = product* 10+(a%10);
			a/=10;
		}
		return product;
	}
	public int min(int a,int b, int c)
	{
		if(a<b &&a<c)
			return a;
		if(b<a && b<c)
			return b;
		return c;
	}
	
	
	
	
	public static void main(String[] args) 
	{
		NonStaticreturnargs obj = new NonStaticreturnargs();
		Scanner sc = new Scanner(System.in);
		int choice = sc.nextInt();
		
		if(choice == 1)
		{
			int a = sc.nextInt();
			int b = sc.nextInt();
			System.out.println(obj.multiply(a,b));
		}
		else if(choice ==2)
		{
			int a = sc.nextInt();
			System.out.println(obj.palindrome(a));
		}
		else
		{
			int a= sc.nextInt();
			int b = sc.nextInt();
			int c = sc.nextInt();
			System.out.println(obj.min(a,b,c));
		}
	}

}
