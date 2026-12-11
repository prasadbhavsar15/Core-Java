package vector;

import java.util.Collection;
import java.util.Collections;
import java.util.Scanner;
import java.util.Vector;

public class ReverseVector 
{
	public static void main(String[] args) 
	{
		Scanner sc =  new Scanner(System.in);
		Vector<Integer> v1 = new Vector<Integer>();
		System.out.println("Enter the Size of Vector :");
		int size = sc.nextInt();
		for ( int i = 0 ; i < size  ; v1.add(sc.nextInt()), i++);
		System.out.println(v1);
		Collections.reverse(v1);
		System.out.println(v1);
		
//		Vector<Integer> result = new Vector<Integer>();
//		for ( int i = v1.size()-1 ;i>=0 ; i--)
//		{
//			result.add(v1.get(i));
//		}
//		System.out.println(result);
		
		int left = 0 ; int right = v1.size()-1;
		while (left < right)
		{
			Integer temp = v1.get(left);
			v1.set(left, v1.get(right));
			v1.set(right, temp);
			left++;
			right--;
		}
		System.out.println(v1);
	
		
		
	}

}
