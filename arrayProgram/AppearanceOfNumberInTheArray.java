package arrayProgram;
import java.util.Scanner;
public class AppearanceOfNumberInTheArray 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter The Size Of Array : ");
		int size = sc.nextInt();
		int a[]=new int[size];
		System.out.println("Enter the Elements Of Array : ");
		for(int i = 0 ; i<a.length ; i++)
		{
			a[i]=sc.nextInt();
		}
		int number = sc.nextInt();
		System.out.println("occurance of the given number is :"+occurance(a, number));
		
	}
	public static int occurance(int a[], int number)
	{
		int count =0;
		for (int i =0 ; i< a.length ;i++)
		{
			if(a[i] == number )
			{
				count++;
			}
		}
		return count;
	}

}
