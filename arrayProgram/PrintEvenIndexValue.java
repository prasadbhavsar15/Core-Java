package arrayProgram;

import java.util.Scanner;

public class PrintEvenIndexValue 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter The Size Of Array : ");
		int size = sc.nextInt();
		int a[]=new int[size];
		System.out.println("Enter the Elements Of Array : ");
		for(int i = 0 ; i<a.length ; i++)
		{
			a[i]=sc.nextInt();
		}
//		evenIndex(a);
		assendingSorted(a);
				
	}
	
	public static void assendingSorted(int a[])
	{
		for ( int i = 0 ; i  < a.length-2 ; i++)
		{
			if(a[i] < a[i+1])
			{
				System.out.println("Array is sorted");				
			}
			else
			{
				System.out.println("");
			}
			
		}
	}
	public static void evenIndex(int a[])
	{
		for (int i = 0 ; i < a.length ; i++)
		{
			if(i%2==0)
			{
				System.out.println(a[i]);
			}
		}
	}
}
