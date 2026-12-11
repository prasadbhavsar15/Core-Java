package encapsulation;

import java.util.Scanner;

public class Question4 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Your Account Number And Initial Bank Account Balance One By One : ");
		MobileApp01 m1 = new MobileApp01(sc.next(), sc.nextDouble());
		System.out.print("Enter ammount Want To Deposite : ");
		m1.displayDetails();
		m1.depositeAmmount(sc.nextDouble());
		m1.displayDetails();
		
	}
}

class BankAccount12
{
	public final String accountNumber;
	private double balance ;
	
	public void setbalance(double ammount)
	{
		balance = balance +ammount;
		
	}
	public double getbalance()
	{
		return balance;
	}
	
	public BankAccount12( String accountNumber , double balance)
	{
		this.accountNumber = accountNumber;
		this.balance = balance;
	}
	public void displayDetails()
	{
		System.out.println("Bank Acoount Number : "+ accountNumber);
		System.out.println("Old Balance         : "+balance);
		System.out.println("Updated Balance     : "+getbalance());
	}
}

class MobileApp01 extends BankAccount12
{

	public MobileApp01(String accountNumber, double balance) 
	{
		super(accountNumber, balance);
	}
	public void depositeAmmount(double ammount)
	{
		setbalance(ammount);
		System.out.println("Amount has been Credited into the account :"+ammount);  
	}
	
	
}