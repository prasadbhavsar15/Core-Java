package methodProblems;

public class Question16
{
	public static void displaymethod()
	{
		System.out.println("Hello world printing ");
		System.out.println("Well-Come to Java Programming ");
		System.out.println("===================================");
	}
	
	public static void printNumber()
	{
		System.out.println("Printing 1 to 10 numbers :");
		for (int i=1;i<=10;i++)
		{
			System.out.print(i+" ");
			
		}
		System.out.println();
		System.out.println("===================================");
	}
	
	public static void printEvenNumber()
	{
		System.out.println("Printing Even numbers between 1 to 20 :");
		for (int i=1;i<=20;i++)
		{
			if(i%2==0)
			{
				System.out.print(i+" ");
			}
		}
		System.out.println();
		System.out.println("===================================");
	}
	public static void printTable()
	{
		System.out.println("printing 5 table :");
		int n = 5;
		for (int i=1 ; i<=10;i++)
		{
			System.out.print(n*i+" ");
		}
		System.out.println();
		System.out.println("===================================");
	}
	
	public static void printPattern()
	{
		System.out.println("Pattern Printing :");
		for (int i = 1;i<=4;i++)
		{
			for (int j=1;j<=4;j++)
			{
				if(i>=j)
				{
					System.out.print(" * ");
				}
			}
			System.out.println();
		}
		System.out.println("===================================");
	}
	
	
	public static void printSquare()
	{
		System.out.println("printing Squre 1 to 10");
		for (int i=1;i<=5;i++)
		{
			int result =0;
			int j = i;
			result = j*j;
			System.out.print(result +" ");
		}
		System.out.println();
		System.out.println("===================================");
	}
	
	public static void sumNumbers()
	{
		System.out.println("Printing sum of 1 to 10 numbers :");
		int sum =0;
		for (int i= 1;i<=10;i++)
		{
			int j = i;
			sum+=j;
		}
		System.out.println("The sum of the 1 to 10 number is : "+sum);
		System.out.println("===================================");
		
	}
	
	public static void printHello()
	{
		System.out.println("Print hello five times : ");
		System.out.println("Printing Hello Five Times :");
		for (int i= 1;i<=5;i++)
		{
			System.out.print(i+".Hello  ");
				
		}
		System.out.println();
		System.out.println("===================================");
		System.out.println();
		System.out.println();
	}
	public static void checkEvenOdd(int a)
	{
		System.out.println("Part 2 ");
		System.out.println();
		System.out.println("Check Even or odd");
		
		if (a%2==0)
		{
			System.out.println(a+" is a even number .");
		}
		else
		{
			System.out.println(a+" is a odd number .");
		}
		System.out.println("===================================");
	}
	
	public static void factorial(int a)
	{
		System.out.println("factorial program ");
		int product =1;
		for (int i =a ;i>=1;i--)
		{
			product*=i;
		}
		System.out.println("factorial of "+a+" is : "+product);
		System.out.println("===================================");
	}
	public static void reverseNumber(int a)
	{
		System.out.println("reverse number");
		for (int i=a ; i>=1;i--)
		{
			System.out.print(i+" ");
		}
		System.out.println();
		System.out.println("===================================");
	}
	public static void sumOfDigits(int a)
	{
		System.out.println("Sum of Digits :");
		int ld , sum=0;
		while (a>0)
		{
			ld = a%10;
			sum+=ld;
			a/=10;
		}
		System.out.println(a+" sum of the digit is "+sum);
		System.out.println("===================================");
	}
	public static void checkPrime(int a)
	{
		int count =0;
		for (int i= 1;i<=a;i++)
		{
			if (a%i==0)
			{
				count ++;
			}
		}
		if(count==2)
		System.out.println(a+" it is a prime number ");
		else
			System.out.println(a+" not a prime number ");
		System.out.println("===================================");
	}
	
	public static void fibonacci(int a)
	{
		System.out.println("Fibonacci series ");
		int sum=0;
		int b=1;
		
		for (int i=1;i<=a;i++)
		{
			System.out.print(sum+" ");
			int temp = sum;
	        sum = b;
	        b = temp + b;
			
		}
	}
		
	public static void main(String[] args) 
	{
		displaymethod();
		printNumber();
		printEvenNumber();
		printTable();
		printPattern();
		printSquare();
		sumNumbers();
		printHello();
		
		
		checkEvenOdd(1); 
		factorial(5);
		reverseNumber(10);
		sumOfDigits(125);
		checkPrime(9);
		fibonacci(10);
	}
	
	
	
	
	
	
	
	
	
	
}
