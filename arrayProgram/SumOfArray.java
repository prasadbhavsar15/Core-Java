package arrayProgram;

import java.util.Arrays;
import java.util.Scanner;

public class SumOfArray 
{
	public static void main(String[] args) 
	{
		int sum =0 , mul = 1;
		Scanner sc = new Scanner(System.in);
		int size = sc.nextInt();
		int a[] = new int [size];
		for ( int i = 0 ; i < a.length ; i++)
		{
			a[i] = sc.nextInt();
		}
		System.out.println("array is : "+ Arrays.toString(a));
		for ( int i = 0 ; i <a.length ; i++)
		{
			sum += a[i];
			mul *= a[i];
		
		}
		System.out.println("Sum of the array is : "+sum);
		System.out.println("Sum of the array is : "+mul);		
		
	}

}
