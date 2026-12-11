package arrayProgram;

import java.util.Arrays;
import java.util.Scanner;

public class ReverseArray 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int sizeA = sc.nextInt();
		int a []= new int[sizeA];
		for ( int i = 0 ; i < a.length ; i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.println(Arrays.toString(a));
		
		for ( int i =0 ;  i< a.length /2 ; i++)
		{
			int temp = a[i];
			a[i] = a[a.length-i-1];
			a[a.length-i-1] = temp;
		}
		System.out.println(Arrays.toString(a));
	}
	

}
