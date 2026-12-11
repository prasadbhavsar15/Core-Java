package arrayProgram;

import java.util.Arrays;
import java.util.Scanner;

public class GIvenElementExistInTheArrayOrNot 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int size = sc.nextInt();
		int a[] = new int [size];
		for ( int i =0 ; i< a.length ; i++)
		{
			a[i] = sc.nextInt();
		}
		int num = sc.nextInt();
//		int index =-1;	
		System.out.println("Given Array Is : "+linearSearch(a , num));
	}
	public static int linearSearch(int a[] ,int num)
	{
		int index =-1;
		for ( int i = 0 ; i < a.length ; i++)
		{
			if(a[i] == num)
			{
				index  = i;
				
			}
			
		}
		return index ;
		
	}

}
