package types_Of_Interfaces;

import java.util.ArrayList;
import java.util.Arrays;
//import java.util.function.Predicate;
import java.util.function.*;

public class FunctionInterface 
{
	public static void main(String[] args) 
	{
		ArrayList<Integer> list = new ArrayList<Integer>(Arrays.asList(12,13,14,15,16,17,18,19,20));
		Function<Integer,Integer> f = t-> 
		{
			int count =0;
			for (int i = 1 ; i<=t;i++)
			{
				if(t%i==0)count++;
			}
			return count;			
		};
		for(Integer e : list)		
		{
			System.out.println(e+" -> "+f.apply(e));
		}
	}

}
