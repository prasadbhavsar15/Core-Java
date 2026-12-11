package methodProblems;

import java.util.Scanner;

public class NsNaargs 
{

	public static void main(String[] args) 
	{
		NsNaargs obj = new NsNaargs();
		System.out.println(obj.userage());
		System.out.println(obj.evenodd());
	}
	public String userage()
	{
		Scanner sc = new Scanner(System.in);
		String name = sc.next();
		return name;
	}
	public int evenodd()
	{
		Scanner sc = new Scanner (System.in);
		int a = sc.nextInt();
		if (a%2==0)
		{
			System.out.println("Even number");
			return 0;
		}
		else
			return 0 ;
	}

}
