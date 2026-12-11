package linked_List;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Scanner;

public class LinkedListQues1 
{
	public static void main(String[] args) 
	{
		ArrayList<Integer> a = new ArrayList<Integer>(Arrays.asList(10,20,30,40));
		Iterator<Integer> e = a.iterator();
		System.out.println(e.next());
		a.remove(Integer.valueOf(20));
//		System.out.println(e.next());
		System.out.println(a);
//		while(e.hasNext())
//		{
//			a.remove(Integer.valueOf(10));
//			System.out.println(e.next());
//		}

		
	}
}
		