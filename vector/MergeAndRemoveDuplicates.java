package vector;

import java.util.Scanner;
import java.util.Vector;

public class MergeAndRemoveDuplicates 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		Vector<Integer> v1 = new Vector<Integer>();
		Vector<Integer> v2 = new Vector<Integer>();
		
		System.out.println("Enter Vector 1 Value");
		for ( int i = 0 ; i < 5 ; v1.add(sc.nextInt()), i++);
 
		System.out.println("Enter second vector value");
		for ( int i = 0 ; i < 5 ;v2.add(sc.nextInt()), i++);
//		System.out.println(v1+"\n"+v2);
		v2.addAll(v1);
		System.out.println("Merge vector is :"+v2);
		Vector<Integer> result= new Vector<Integer>();
		for( Integer e : v2)
		{
			if (!result.contains(e))result.add(e);
		}
		System.out.println("Result : "+result);
		
					
	}
	
}

