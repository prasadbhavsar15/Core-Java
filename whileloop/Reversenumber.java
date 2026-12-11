package whileloop;
public class Reversenumber {

	public static void main(String[] args) 
	{
		int ld,rev=0;
		int a = Integer.parseInt(IO.readln("Enter a number : "));
		while (a>0)
		{
			ld = a%10;
			rev=rev*10+ld;
			a = a/10;
		}
		System.out.println("Reverse Interger is : "+rev);
	}

}
