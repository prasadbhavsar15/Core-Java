package paternprogam;

public class Pattern17 
{

	public static void main(String[] args) 
	{
		int space=0;
		int star =9;
		for (int i=1;i<=9;i++)
		{
			for (int j=1;j<=space;j++) // for mirror printing
			{
				System.out.print("   ");
			}
			for(int j = 1;j<=star;j++)
			{
				System.out.print(" * ");
			}
			if(i<=4)
			{
				space++;//mirror printing
				star-=2;
			}
			else
			{
				space--;//mirror printing
				
				star+=2;
			}
			
			System.out.println();
			
		}
	}

}
