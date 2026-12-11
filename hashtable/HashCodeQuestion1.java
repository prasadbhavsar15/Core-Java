package hashtable;

import java.util.Hashtable;
import java.util.Map;
import java.util.Scanner;
public class HashCodeQuestion1 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		Hashtable<Integer, Integer> table = new Hashtable<Integer, Integer>();
		table.put(101, 98); 
		table.put(102, 88); 
		table.put(103, 78); 
		table.put(104, 88);
//		System.out.println(table.put(101, 98));
//		System.out.println(table.put(101, 99));
//		System.out.println(table.get(101));// getting value 
//		System.out.println();
//		table.remove(101);
//		System.out.println(table);
//		System.out.println(table.contains(78));
//		System.out.println(table.containsKey(102));
//		System.out.println(table.size());
//		System.out.println(table.keys());
//		System.out.println(table.elements());
//		System.out.println(table.keySet());
		for (Integer key : table.keySet())
		{
			System.out.println(key);
			
		}
		for (Integer values : table.values())
		{
			System.out.println(values);
		}
		for (Map.Entry<Integer, Integer> set : table.entrySet())
		{
			System.out.println(set);
		}
		
		
		
	}

}
