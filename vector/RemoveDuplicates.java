package vector;

import java.util.Scanner;
import java.util.Vector;

public class RemoveDuplicates 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		Vector<Integer> v1 = new Vector<Integer>();
		System.out.println("Enter the Size Of the Vector");
		int size = sc.nextInt();
		for ( int i = 0 ;i < size ; v1.add(sc.nextInt()), i ++);
		System.out.println(v1);
		Vector<Integer> result = new Vector<Integer>();
		for(Integer e : v1)
		{
			if(!result.contains(e))result.add(e);

		}
			
		
	}

}
