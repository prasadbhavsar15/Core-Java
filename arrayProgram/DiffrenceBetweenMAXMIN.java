package arrayProgram;

import java.util.Arrays;
import java.util.Scanner;

public class DiffrenceBetweenMAXMIN 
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
		System.out.println("Diffrence is : "+diffrence(a));
	}

	public static int diffrence(int a[])
	{
		int min = Integer.MAX_VALUE;
		int max = Integer.MIN_VALUE;
		for( int i =0 ; i<a.length;i++)
		{
			if(min > a[i])
			{
				min = a[i];
			}
			if (max < a[i])
			{
				max = a[i];
			}
		}
		return max - min ;
		
	}
}
