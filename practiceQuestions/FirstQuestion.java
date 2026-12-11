package practiceQuestions;

public class FirstQuestion {

	public static void main(String[] args) 
	{
		{
			System.out.print("Number 1 to 10           : ");
			for (int i=1;i<=10;System.out.print(i+" "),i++);
			System.out.print("\nReverse Number 10 to 1   : ");
			for (int i=10;i>=1;System.out.print(i+" "),i--);
		}
		
		// multiplication program 
		
		{
			System.out.println("\n\nMultiplication");
			
			int mul=1;
			for (int i=1;i<=5;i++)
			{
				mul*=i;
			}
			System.out.println("\nproduct of 1 to 5 number is : "+mul);
		}
		
		//given integer and print within given range
		
		System.out.println("\n\nPrint Within the range");
		{
			int value1=Integer.parseInt(IO.readln("Enter a Minimum number :"));
			int value2=Integer.parseInt(IO.readln("Enter a Maximum number :"));
			if (value1>value2) 
			{
				IO.print("invalid input");
				
			}
			else 
			{
				for (;value1<=value2; value1++)
				{
	
						IO.print(value1+" ");
				}
			}
		}
		
		// factorial of given integer
		
		{
			System.out.println("\n\nFactorial program");
			int product=1;
			int num1=Integer.parseInt(IO.readln("Enter a number : "));
			if (num1<0)
				System.out.println("negative number facotrial is not possible");
			else
			{
				for (int i=1;i<=num1;i++)
				{
					product *=i;
				}
				System.out.println("Factorial of "+num1+" : "+product);
			}
		}
		
		System.out.println("n\nSum of factors");
		{
			int sum=0;
			int num1=Integer.parseInt(IO.readln("Enter a number for sum : "));
			if (num1<0)
			{
				System.out.println("Negative number is not possible ");
			}
			else
			{
				for(int i=1;i<=num1;i++)
				{
					if(num1%i==0)
					{
						sum +=i;
					}
				}
				System.out.println("Sum of Factors is : "+sum);
			}
		}
		
	}

}
