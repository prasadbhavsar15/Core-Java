package arrayProgram;

import java.util.Arrays;
import java.util.Scanner;

public class SortedArrayAccendingOrder 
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
		System.out.println("arrays sorted : "+sortedArray(a));
	}
	public static boolean sortedArray(int a[])
	{
		boolean sorted = false;
		for ( int i = 0 ; i < a.length-1 ; i++)
		{
			if ( a[i] < a[i+1])
			{
				sorted = true;
			}
			else
			{
				sorted = false;
			}
		}
		return sorted;
	}
}
