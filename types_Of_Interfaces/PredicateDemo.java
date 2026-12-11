package types_Of_Interfaces;

import java.util.*;
import java.util.function.Predicate;

public class PredicateDemo 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		ArrayList<Integer> list = new ArrayList<Integer>(Arrays.asList(12,13,14,15,16,17,18,19,20));
		Predicate<Integer> p = t->
		{


				if (t%2==0)
				{
					return true ;
				}

				return false;
			
		};
		for(Integer e : list)
		{
			if (p.test(e)) System.out.println(e);
		}
	}
}

//class myPredicate implements Predicate
