package demo;

public class DivisibleBy5and11 
{
	public static void main(String[] args) 
	{
		int a=55;
		String result =(a%5==0 && a%11==0)?"divisible by 5 an 11":"Not divisible by 5 and 11";
		System.out.println(result);
		
	}

}
