package arrayProgram;
import java.util.Arrays;
import java.util.Scanner;

public class CountEvenOddInArray 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter the size of array : ");
		int size = sc.nextInt();
		
		int a [] = new int [size];
		for ( int i = 0 ;i < a.length ; i++)
		{
			a[i] = sc.nextInt();
		}
		System.err.println("Given Array is : "+Arrays.toString(a));
//		evenOdd(a);
		SecondLargest(a);
	}
	
	public static void SecondLargest(int a[])
	{
		int first = Integer.MIN_VALUE;
		int second = Integer.MIN_VALUE;
		for ( int i = 0 ; i < a.length ; i++)
		{
			if(a[i] > first)
			{
				first = a[i];
				
			}
			if(second <first)
			second = first;
		}
		System.out.println( "Second largest : "+second);
		
		
	}
	
	public static void evenOdd(int a [])
	{
		int even = 0 , odd = 0 ;
		for ( int i = 0 ; i < a.length ; i++)
		{
			if (a[i] % 2==0)
			{
				even ++;
			}
			else
			{
				odd++;
			}
		}
		System.out.println("Even Element in Array : "+even);
		System.out.println("Odd Element in Array : "+odd);
	}
	

}
