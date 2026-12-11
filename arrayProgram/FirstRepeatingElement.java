package arrayProgram;

import java.util.Arrays;
import java.util.Scanner;

public class FirstRepeatingElement 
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
		System.out.println(firstRepeating(a));
	}
	public static int firstRepeating(int a[])
	{
		int[] b = new int[a.length];
		int count =0;
		for ( int i = 0 ; i < a.length ; i++)
		{
			b[i] = a[i];
		}
		System.out.println("B Array is : "+Arrays.toString(b));
		for ( int i = 0 ; i <a.length ; i++)
		{
			for ( int j = 0 ; j < b.length ; j++)
				if(a[i] == b[j])
				{
					count++;
				}
		}
		return count;
	}

}
