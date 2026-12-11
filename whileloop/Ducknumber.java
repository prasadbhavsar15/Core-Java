package whileloop;
public class Ducknumber {

	public static void main(String[] args) 
	{
		int product=1,ld;
		int a = Integer.parseInt(IO.readln("Enter a number : "));
		while(a>0)
		{
			ld=a%10;
			product*=ld;
			a=a/10;
		}
		if(product ==0)
			System.out.println("Not a Duck Number");
		else
			System.out.println("Duck number");

	}

}
