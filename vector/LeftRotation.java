package vector;

import java.util.Scanner;
import java.util.Vector;

public class LeftRotation
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner (System.in);
		Vector< Integer> v1 = new Vector<Integer>();
		int size1 = sc.nextInt();
		for ( int i = 0 ; i < size1 ; v1.add(sc.nextInt()),i++);
		System.out.println(v1);
		System.out.println("Enter Number of left Rotation :");
		int n = sc.nextInt();
		for( int i = 1 ; i <=n%size1 ; i++)
		{
			Integer temp = v1.get(0);
			for ( int a = 1 ; a<=v1.size()-1; v1.set(a-1, v1.get(a)),a++);
			v1.set(v1.size()-1 , temp);
		}
		System.out.println(v1);
	}

}
