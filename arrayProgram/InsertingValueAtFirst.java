package arrayProgram;

import java.util.Arrays;
import java.util.Scanner;

public class InsertingValueAtFirst 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int sizeA = sc.nextInt();
		int a[]=new int[sizeA];
		for(int i = 0 ; i < a.length ; i++)
		{
			a[i] = sc.nextInt();
		}
		System.out.println(Arrays.toString(a));
		int n = sc.nextInt();
		int b[] = new int[a.length+1];
		for ( int i = 0 ; i < a.length ; i++)
		{
			b[i+1] = a[i];
		}
		b[0] = n;
		System.out.println(Arrays.toString(b));
		
		sc.close();
	}

}
