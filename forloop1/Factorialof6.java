package forloop1;

public class Factorialof6 {

	public static void main(String[] args) 
	{
		int fact=1;
		int n=6;
		for( int i=1;i<n;i++)
		{
			if(n%i==0)
			{
				System.out.println("Factors of 6 is : "+i);
			}
		}
	}

}
