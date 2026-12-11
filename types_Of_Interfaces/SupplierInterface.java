package types_Of_Interfaces;
import java.util.*;
import java.util.function.Supplier;
public class SupplierInterface 
{
	public static void main(String[] args) 
	{
		Supplier<Integer> s = () -> (int)(Math.random()*10000);
		
		for (int i =1 ; i <=5;i++)
		{
			IO.println(s.get());
		}
	
		
	}

}

