package whileloop;

import java.util.Scanner;

public class Palindromeinrange 
{

	public static void main(String[] args) 
	{
		
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
	
		for( int i =a;i<=b;i++)
		{
			int ld , store=0;
			int temp=i;
			while(temp>0)
			{
				ld = temp%10;
				store = store*10+ld;
				temp=temp/10;
			}
			if(store==i)
			{
				System.out.println(store);
			}
		
				
		}
		
	}
}