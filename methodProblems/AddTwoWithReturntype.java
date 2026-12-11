package methodProblems;

import java.util.Scanner;
import java.util.concurrent.ForkJoinPool.ManagedBlocker;

public class AddTwoWithReturntype 
{
	public static int add()
	{
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		return a+b;
	}
	public static void main(String[] args) {
		System.out.println(add());
	}
}
