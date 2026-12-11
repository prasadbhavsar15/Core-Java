package arrayProgram;

import java.util.Arrays;
import java.util.Scanner;

public class LargestElementInArray 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		int size = sc.nextInt();
		int a [] = new int[size];
		for (int i = 0 ; i < a.length ; i++)
		{
			a[i] = sc.nextInt();
		}
		System.out.println(Arrays.toString(a));
	
	int max  =0;
	for (int i =0 ; i < a.length ; i++)
	{
		if(max < a[i])
		{
			max = a[i];
		}
	}

	
	System.out.println(max);
	
}
}
