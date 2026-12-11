package arrayProgram;

import java.util.Arrays;
import java.util.Scanner;



public class ElementExistInArray 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner (System.in);
		int size = sc.nextInt();
		int a[] = new int[size];
		for (int i = 0 ; i < a.length ; i++)
		{
			a[i] = sc.nextInt();
		}
		System.out.println("Given Array : "+Arrays.toString(a));
		int n = sc.nextInt();
		
		System.out.println("Index Value of the element is :"+checkElement(a, n));
	}
	public static int checkElement(int a[] , int n)
	{
		int temp = -1;
		for ( int i = 0 ; i < a.length ; i++)
		{
			if( a[i] == n)
			{
				temp = a[i-1];
			}
		}
		return temp;
	}

}
