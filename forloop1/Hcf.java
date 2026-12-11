package forloop1;

import java.util.Scanner;

public class Hcf 
{

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int num1 = sc.nextInt();
		int num2= sc.nextInt();
		
		for (int i=num1;num1>=1;i--)
		{
			if(num1%i==0 &&num2%i==0)
			{
				System.out.println("hcf is : "+i);
				break;
			}
			
		}

	}

}
