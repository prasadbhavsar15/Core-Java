package demo;
import java.util.Scanner;
public class Student
{
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        String name = sc.next();
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        if(a < 0 || a > 100 || b < 0 || b > 100 || c < 0 || c > 100)
        {
            System.out.println("Invalid Marks");
        }
        else
        {
            int total = a+b+c;
            float avg = (a+b+c)/3;
            System.out.println("Total = "+total);
            System.out.println("Average = "+avg);
            if(avg>=35)
            {
                System.out.println("Result = Pass");
            }
            else
            {
                System.out.println("Result = Fail");
            }
            
        }

    }
}