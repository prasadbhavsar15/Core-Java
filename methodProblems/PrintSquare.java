package methodProblems;

import java.util.Scanner;

public class PrintSquare 
{
	public static void Square(int num)
	{
		System.out.println(num*num);
	}

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		Square(num);

	}

}
