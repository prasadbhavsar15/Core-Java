package demo;

public class LargestAmongFourvariables 
{
	public static void main(String[] args) 
	{
		int a=54,b=59,c=101,d=300;
		int largest =(a>b && a>c && a>d) ? a:(b>c && b>d)? b:(c>d)?c:d;
		System.out.println("Largest number is :"+largest);
		
	}

}
