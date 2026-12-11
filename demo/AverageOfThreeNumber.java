package demo;
import java.util.Scanner;
public class AverageOfThreeNumber 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		//Enter the three values
		System.out.println("Enter First number : ");
		int a = sc.nextInt();
		System.out.println("Enter Second number : ");
		int b = sc.nextInt();
		System.out.println("Enter Third number : ");
		int c = sc.nextInt();
		//avg calculate 
		double avg = (a+b+c)/3.0;
		//storing the answer..
		System.out.printf("the average of Three number is : %.2f",avg);
		sc.close();
	}

}
