package enumerationInterface;
import java.util.*;
public class EnumerationDemo 
{
	public static void main(String[] args) 
	{
//		Vector<Integer> v = new Vector<Integer>(Arrays.asList(20,21,23,24,45,26,27));
//		
//		// 2nd way ....
//		Enumeration<Integer> e = v.elements();
//		while(e.hasMoreElements())
//		{
//			Integer temp = e.nextElement();
//			if(temp%2==0)
//			{
//				System.out.println(temp);
//			}
//		}
		 
		Hashtable<Character, Integer> table = new Hashtable<Character, Integer>();
		table.put('A', 25); table.put('c', 30); table.put('b', 27); table.put('d', 56); table.put('e', 89);
		
		Enumeration<Integer> en = table.elements();
		while(en.hasMoreElements())
		{
			System.out.println(en.nextElement());
		}
		
		
		
	}

}
