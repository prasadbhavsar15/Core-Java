package exceptionPrograms;

import java.util.Scanner;

public class BankAcoountSystem
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter acoount holder name and initial balance one by one");
		String name = sc.nextLine();
		double balance = sc.nextDouble();
		double ammount = sc.nextDouble();
		
		BankAccount b = new BankAccount(name, balance);
		try 
		{
		b.withdraw(ammount);
		}
		catch(InsufficientBalanaceException e)
		{
			System.out.println(e.getMessage());
		}
		System.out.printf("Remaining Balannce :%.2f",b.getBalance());

	}

}
class InsufficientBalanaceException extends Exception
{
	public InsufficientBalanaceException(String errorMessage) 
	{
		super(errorMessage);
	}

		
}
class BankAccount
{
	private String accountHolderName;
	private double balance ;
	public BankAccount(String accountHolderName, double balance) 
	{
		super();
		this.accountHolderName = accountHolderName;
		this.balance = balance;
	}
	public String getAccountHolderName() 
	{
		return accountHolderName;
	}
	public void setAccountHolderName(String accountHolderName) 
	{
		this.accountHolderName = accountHolderName;
	}
	public double getBalance() 
	{
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public void withdraw(double ammount) throws InsufficientBalanaceException
	{
		if (ammount <= 0  )
		{
			throw new InsufficientBalanaceException("Invalid Withdrawal ammount");
			
		}
		else if (ammount > balance )
		{
			throw new InsufficientBalanaceException("invalid balance ");
		}
		else 
		{
			balance -= ammount;
			System.out.println("WIthdrawal succesfull .. !");
		}
	}
	
}