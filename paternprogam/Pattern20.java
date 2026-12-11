package paternprogam;

public class Pattern20 
{
	public static void main(String[] args) 
	{
		int space =5;
		int starSpace =1;
		for (int i=1;i<=6;i++)
		{
			// adding sapce
			for (int s =1;s<=space;s++)
			{
				System.out.print(" ");
			}
			//take a loop to print starsapce
			int x= 1;
			int num =i-1;
			int den =1;
			for (int b=1 ;b<=starSpace;b++)
			{
				System.out.printf(x+" ");
				x=(x*num)/den;
				num--;
				den++;
			}
			space --;
			starSpace ++;
			System.out.println();
		}
	}

}
