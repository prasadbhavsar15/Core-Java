package arrayProgram;

import java.util.Arrays;
import java.util.Scanner;

public class AverageOfArray 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int size = sc.nextInt();
		int a[] = new int[size];
		for ( int i = 0 ; i<a.length ; i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.println("Given Array is : "+Arrays.toString(a));
		System.out.println("Average is :"+avgArray(a));
				
	}
	public static double avgArray(int a[])
	{
		double sum = 0;
		for(int i = 0 ; i<a.length ; i++)
		{
			sum +=a[i];
		}
		return sum / a.length;
	}

}
