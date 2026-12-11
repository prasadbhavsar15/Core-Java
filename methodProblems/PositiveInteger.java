package methodProblems;

import java.util.Scanner;

public class PositiveInteger 
{
	public static boolean check()
	{
		Scanner sc  = new Scanner(System.in);
		int a = sc.nextInt();
		if(a<1)
		{
			return false;
		}
		return true;
	}
	public static void main(String[] args) {
		System.out.println("integer positive : "+ check());
	}
}
