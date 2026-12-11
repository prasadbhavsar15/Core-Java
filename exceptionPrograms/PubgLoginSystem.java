package exceptionPrograms;

import java.util.*;

public class PubgLoginSystem 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner (System.in);
        try
        {
            int id = sc.nextInt();
            String password = sc.next();
            if( password.length() >= 6)
            {
                System.out.println("LoginSuccessful");
            }
            else
            {
                System.out.println("Invalid Player Password");
            }
            
        }           
        catch (InputMismatchException e)
        {
            System.out.println("Invalid Player ID");
        }    
    }
}
