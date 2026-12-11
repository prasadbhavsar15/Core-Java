package arrayProgram;

import java.util.Arrays;
import java.util.Scanner;

public class RightRotationProgram 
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
		System.out.println("Given Array is : "+Arrays.toString(a));	
		int n = sc.nextInt();
//		rightRotation(a, n);
//		System.out.println("Right Rotation value :"+ Arrays.toString(a));
		leftRotation(a,n);
		System.out.println("Left Rotation value :"+ Arrays.toString(a));

		
	}
	public static int[] rightRotation(int a[] , int n)
	{

		for ( int x = 1 ; x<=n ; x++)
		{
			int temp = a[a.length-1];
			for ( int i = a.length-1 ; i >=1 ; i--)
			{
				a[i] = a[i-1];
			}
			a[0]= temp;
		}
		return a;		
	}
	public static int [] leftRotation(int a [] , int n )
	{
		for ( int x = 1 ; x <= n ; x++)
		{
			int temp = a[0];
			for ( int i = 0  ; i <a.length-1 ; i++)
			{
				a[i] = a[i+1];				
			}
			a[a.length-1] = temp; 
		}
		return a;
	}

}
