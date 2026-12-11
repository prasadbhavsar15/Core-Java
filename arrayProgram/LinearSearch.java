package arrayProgram;

import java.util.Arrays;
import java.util.Scanner;

public class LinearSearch 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int size = sc.nextInt();
		int a[]= new int [size];
		for (int i = 0 ; i<a.length ; i++)
		{
			a[i] = sc.nextInt();
		}
		System.out.println("Array is : "+Arrays.toString(a));
		int n = sc.nextInt();
		boolean isValue = false;
		for ( int e : a)
		{
			if(e == n) {
				isValue = true;
			}			
		}
		System.out.println("VAlue is "+isValue);
		
	}

}
