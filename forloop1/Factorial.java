package forloop1;



public class Factorial {

	public static void main(String[] args) 
	{
		int mul=1;
		int a =Integer.parseInt(IO.readln("Enter a number : "));
		for (int i=a;i>=1;i--)
		{
			mul*=i;

			
		}
		IO.println("Factorial of "+a+" given number is : "+mul);
	}

}
