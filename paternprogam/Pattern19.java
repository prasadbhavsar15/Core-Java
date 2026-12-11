package paternprogam;

public class Pattern19 
{
	public static void main(String[] args) 
	{
		int space =4;
		int starspae=1;
		for (int i=1;i<=5;i++)
		{
			//take loop to print space;
			for (int a=1;a<=space;a++)
			{
				System.out.print(" ");
			}
			//take a loop to print starspace
			for(int b=1;b<=starspae;b++)
			{
				System.out.print(b+" ");
			}
			space--;
			starspae++;
			System.out.println();
		}
	}

}
