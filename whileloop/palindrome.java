package whileloop;

import java.util.Scanner;

public class palindrome {

	public static void main(String[] args) 
	{
		int ld , store=0;
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int temp=a;
		while (a>0)
		{
			ld = a%10;
			store = store*10+ld;
			a/=10;
		}
		if (store == temp)
		{
			System.out.println("Number is palindrome");
		}
			else
			{
				System.out.println("Number is not palindrome");
			}
	}

}
