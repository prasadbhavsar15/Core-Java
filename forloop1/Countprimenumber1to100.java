package forloop1;

public class Countprimenumber1to100 {

	public static void main(String[] args) 
	{
		int count =0;
		for (int n = 1;n<=100;n++)
		{
			for(int i=1;i<n;i++)
			{
				if (n%1==0)
				{
					count++;
					
				}
			}
			if(count==2)
			{
				System.out.println(n);
			}
		}
	}

}
