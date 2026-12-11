package arrayProgram;

import java.util.Arrays;
import java.util.Scanner;

public class IntroIntoArray 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);

		// step 01 = making array using  literals 
		// The main Problem in literals Array is not accepting user Input ..
		{
			int a [] = {10,20,30,40,50};
			System.out.println("Array Element is : "+Arrays.toString(a)); // represent array is systematically..
			for (int i = 0 ; i < a.length ; i++)
			{
				System.out.println(a[i]); // This is not Systematic manner to represent Array
			}
				
			System.out.println("Array Length is : "+a.length);
		}
		{
			// Step 02 = Making Array using new keywords
			// In this Methods we accepting user Inputs 
			System.out.println("Enter the size of the array : ");
			int size = sc.nextInt();
			int a [] = new int[size];
			for (int i =0 ; i <= a.length-1 ; i++)
			{
				a[i] = sc.nextInt();
			}
			System.out.println("User Define Array Is : "+Arrays.toString(a));
		}

		
	}

}
