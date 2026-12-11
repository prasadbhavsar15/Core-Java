package arrayProgram;

import java.util.Arrays;
import java.util.Scanner;

public class ProductOdEvenElement 
{
	public static void main(String[] args) {
			
		Scanner sc = new Scanner (System.in);
		int size = sc.nextInt();
		int a [] =new int [size];
		for ( int i =0 ; i < a.length ; i++ )
		{
			a[i] = sc.nextInt();
		}
		System.out.println(Arrays.toString(a));
		int product = 1;
		for( int i=0 ; i< a.length ; i++)
		{
			if(a[i] % 2==0 )
			{
				product *=a[i];
				
			}
		}
		System.out.println(product);
	}
	

}
