package demo;

import java.util.Scanner;

public class Largesttwo 
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		
		int largest=(a>b)?a:b;
		System.out.println("largest number is :"+largest);
		
	}

}
