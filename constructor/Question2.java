package constructor;
import java.util.Scanner;
public class Question2 
{
	public static void main(String[] args) 
	{
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Account Holder Name  Then Enter Acount Numbe then Enter your initial balance" );
		String accHoldername = sc.nextLine();
		String accNumber = sc.nextLine();
		double balance = sc.nextDouble();
		
		BankAccount b1= new BankAccount(accHoldername, accNumber , balance);
		b1.deposite(500);
		b1.withdraw(1000);
		b1.displayBal();
	}
}

class BankAccount
{ 
	// step 1 decalre variables 
	public String accHoldername;
	public String accNumber;
	public double balance;
	
	public BankAccount(String accHoldername, String accNumber, double balance) 
	{
		this.accHoldername = accHoldername;
		this.accNumber = accNumber;
		this.balance = balance;
	}
	// step 3 write any method required
	public void deposite(double ammount)
	{
		balance = balance+ammount;
		System.out.println("Deposite ammount sucessfully");	
	}
	
	public void withdraw(double ammount)
	{
		if(ammount <=balance)
		{
			balance = balance - ammount;
			System.out.println("Withdraw Successfully ...");
			
		}
		else
		{
			System.out.println("Insufficient Balance ... ");
		}
	}
	
	public void displayBal()
	{
		System.out.println("current balance = "+balance);
		System.out.println("Account Holder Name :"+accHoldername);
		System.out.println("Acoount Number"+accNumber);
	}
	
		
}
