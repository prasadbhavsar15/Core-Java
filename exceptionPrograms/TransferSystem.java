package exceptionPrograms;

import java.util.*;

public class TransferSystem 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        Account a = new Account();
        int balance = sc.nextInt();
        int tAmt = sc.nextInt();
        String pin = sc.next(); 
        try
        {
        	a.pinLength(pin);
        	System.out.println("Remaining Balance: "+a.transferAmt(balance, tAmt));
        	
        }
        catch(ArithmeticException e)
        {
        	System.out.println(e.getMessage());
        }
        catch(InputMismatchException e)
        {
        	System.out.println(e.getMessage());
        }
        
    }
}
class Account
{
    public  int transferAmt(int balance , int tAmt) throws ArithmeticException
    {
        if (balance >= tAmt)
        {
            return balance - tAmt ;
        }
        else
        {
            throw new ArithmeticException("Insufficient balance");
        }
    }
    public void pinLength(String pin) throws InputMismatchException
    {
    	if (pin.length() == 4)
    	{
    		System.out.println("Transfer Successful ");
    	}
    	else
    	{
    		throw new InputMismatchException("Password must be 4 ");

    	}
    }
    
}

