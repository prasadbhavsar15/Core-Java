package whileloop;


public class Sumofthedigits {

	public static void main(String[] args) 
	{
		int sum=0,ld;
		int product=1;
	
		int a = Integer.parseInt(IO.readln("Enter a number : "));
		while(a>0)
		{
			ld=a%10;
			sum+=ld;
			product*=ld;
			a=a/10;
		}
		System.out.println("Sum of the given integer is : "+sum);
		System.out.println(("Product of given interger is : "+product));
		if(sum==product)
		{
			System.out.println("spy number");
		}
		else 
			System.out.println("Not a spy number");
	}

}
