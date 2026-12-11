package arrayProgram;

import java.util.Arrays;
import java.util.Scanner;

public class InsertingValueInLast 
{
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int size = sc.nextInt();
		int a[] = new int[size];
		for (int i = 0 ; i < a.length ; i++)
		{
			a[i] = sc.nextInt();
		}
		int n = sc.nextInt();
		int b [] = new int [a.length+1];
		for (int i = 0 ; i < a.length ; i++)
		{
			b[i] = a[i];
		}
		b [b.length-1 ] = n;
		System.out.println(Arrays.toString(a));
		System.out.println(Arrays.toString(b));
		
		
	}

}
