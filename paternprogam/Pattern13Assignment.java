package paternprogam;

public class Pattern13Assignment 
{

	public static void main(String[] args) 
	{
		for (int i= 1;i<=5;i++)
		{
			for (int j=1;j<=5;j++)
			{
				System.out.print(" "+i+" ");
			}
			System.out.println();
		}
		System.out.println();
		for (int i = 1; i<=5;i++)
		{
			for (int j = 5 ;j>=1;j--)
			{
				System.out.print(" "+j+" ");
			}
			System.out.println();
		}
		System.out.println();
		int x =1;
		for (int i = 1;i<=5;i++)
		{
			for (int j =1;j<=5;j++)
			{
				System.out.print(" "+x+" ");
				x++;
			}
			System.out.println();
		}
			System.out.println();
		
			int y=1;
			for (int i =1 ; i<=5;i++)
			{	
				y=i;
			
				for (int j = 1;j<=5;j++)
				{
					
						System.out.print(" "+y+" ");
						y++;
				}
				System.out.println();
			}
		
		System.out.println();
		for(int i = 1;i<=4;i++)
		{
			for (int j=1;j<=5;j++)
			{					
					System.out.print(" "+i*j+" ");
			}
			System.out.println();
		}

	}

}
