package linkedlinkList;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Coderide_Question1 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		LruChacheSimulator l = new LruChacheSimulator();
		// System.out.println("Enter capacity of LruChacheSimulator");
		int choice = sc.nextInt();
		// System.out.println("Enter a String : ");
		sc.nextLine();
		
		String s = sc.nextLine();
		String a[] =s.split(" ");
		for (int i =0 ; i<= a.length-2;i++)
		{
			if(!l.map.containsKey(a[i]))
			{
				if(l.map.size()<choice)
				{
					l.map.put(a[i], 0);
				}
				else
				{
					l.map.pollFirstEntry();
					l.map.put(a[i], null);
				}
			}
			else
			{
				l.map.pollFirstEntry();
				l.map.put(a[i], null);
				
			}
			
		}
		for(Map.Entry<String, Integer> m : l.map.entrySet())
		{
			System.out.println(m.getKey());
		}
		
		
		
		
	}

}
class LruChacheSimulator
{
	LinkedHashMap<String, Integer> map = new   LinkedHashMap<String, Integer>();

	@Override
	public String toString() {
		return "LruChacheSimulator [map=" + map + "]";
	}
	
	  

	
}
