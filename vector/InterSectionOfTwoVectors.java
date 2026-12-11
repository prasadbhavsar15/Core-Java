package vector;

import java.util.Scanner;
import java.util.Vector;

public class InterSectionOfTwoVectors 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		Vector<Integer> v1 = new Vector<Integer>();
		Vector<Integer> v2 = new Vector<Integer>();
		System.out.print("Enter Size Of Vector : ");
		int n = sc.nextInt(); 
		System.out.println("Enter first Vector Value :");
		for ( int i = 0 ; i < n ; v1.add(sc.nextInt()), i++);

		System.out.println("Enter Second Vector Value :");
		for ( int i = 0 ; i < n ; v2.add(sc.nextInt()), i++);
		System.out.println(v1 +"  "+v2);
		v1.retainAll(v2);
		System.out.println(v1);
	}
}
