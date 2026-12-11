package methodProblems;

import java.util.Scanner;

public class NoArgument {

	public static void main(String[] args) 
	{
		System.out.println(display());
	}
	public static int display()
	{
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		return num;
	}

}
