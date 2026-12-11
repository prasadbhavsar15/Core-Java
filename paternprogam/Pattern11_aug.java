package paternprogam;

public class Pattern11_aug 
{

	public static void main(String[] args) 
	{
		System.out.println("Program 1.");
		for (int i=1;i<=5;i++)
		{
			for(int j = 1;j<=5;j++)
			{
				if(i==j||i+j==6)
				{
					System.out.print(" 0 ");
				}
				else
				{
					System.out.print(" 1 ");
				}
			}
			System.out.println();	
		}
		System.out.println("Program 2.");
		
		for(int i= 1;i<=5;i++)
		{
			for(int j=1;j<=5;j++)
			{
				if(i+j==6 || i==5||j==5)
				{
					System.out.print(" * ");
				}
				else
				{
					System.out.print("   ");
				}
			}
			System.out.println();
		}
		System.out.println("Program 3.");
		int a=1;
		for (int i= 1;i<=5;i++)
		{
			for (int j = 5;j>=1;j--)
			{
				if(i>=j)
				{
					System.out.printf(" %2d",a);
					a+=2;
				}
				else
				{
					System.out.print("   ");
				}
			}
			System.out.println();
		}
		
		System.out.println("Program 4.");
		for(int i= 5;i>=1;i--)
		{
			for (int j = 5;j>=1;j--)
			{
				if(i>=j)
				{
					System.out.print(" "+j+" ");
				}
				else
				{
					System.out.print("   ");
				}
			}
			System.out.println();
		}
		
		System.out.println("Program 5.");

		for (int i=5;i>=1;i--)
		{
			char ch ='A';
			for (int j=5 ; j>=1;j--)
			{
				if(i>=j||i==j)
				{
					System.out.print(" "+ch+" ");
					ch++;
				}
				else
				{
					System.out.print("   ");
				}
			}
			System.out.println();
		}
		
		System.out.println("Program 6.");
		
		for (int i = 1;i<=5;i++)
		{
			for (int j= 5;j>=1;j--)
			{
				if(i>=j)
				{
					System.out.printf("  *  ");
					
				}
				else
				{
					System.out.print("   ");
				}
			}
			System.out.println();
		}
	}

}
