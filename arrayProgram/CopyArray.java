package arrayProgram;

import java.util.Arrays;
import java.util.Scanner;

public class CopyArray 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int size = sc.nextInt();
		int a[] = new int[size];
		for ( int i = 0 ; i < a.length ; i++)
		{
			a[i] = sc.nextInt();
		}
		System.out.println("Given Array is : "+Arrays.toString(a));
		copyElement(a);
		System.out.println("Copy Array is  : "+Arrays.toString(copyElement(a)));
	}
	public static int [] copyElement(int a[])
	{
		int b[] = new int[a.length];
		{
			for ( int i = 0 ; i < a.length ;i++)
			{
				b[i] = a[i];
			}
			return b;
		}
		
	}

}
