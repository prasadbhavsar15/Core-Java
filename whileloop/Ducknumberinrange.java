package whileloop;

import java.util.Scanner;

public class Ducknumberinrange {

	public static void main(String[] args) 
	{
	
		Scanner sc = new Scanner(System.in);
		int min = sc.nextInt();
		int max = sc.nextInt();
		for (int num =min;num<=max;num++)
		{
			int ld;
			int product=1;
			int temp = num;
			while(temp>0)
			{
				ld= temp %10;
				product = product*ld;
				temp/=10;
			}
			if(product==0)
			{
				System.out.println(num);
			}
		}
	}

}
