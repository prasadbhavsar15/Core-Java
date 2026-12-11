package encapsulation;

public class Question1 
{

}

class BankAccount
{
	private String accountNumber;
	private double balance;
	public BankAccount(String accountNumber, double balance)
	{
		this.accountNumber = accountNumber;
		this.balance = balance;
	}
	public void deposite(double ammount)
	{
		if(ammount > 0)
		{
			balance+=ammount;
			System.out.println("Ammount of "+ammount+" is been deposted");
		}
		else 
		{
			System.out.println("Invalid deposite aamount");
		}
	}
	public void withdraw(double ammount)
	{
		if (ammount>0 && ammount<=balance)
		{
			balance -= ammount;
			System.out.println("Withdrawal ammount"+ammount+" is done succesfully");
		}
		else 
		{
			System.out.println("Insufficient balance");
		}
	}
	public double getBalance()
	{
		return balance;
	}
	public String getAccountnumber()
	{
		return accountNumber;
	}
}

class MobileApp extends BankAccount
{

	public MobileApp(String accountNumber, double balance) 
	{
		super(accountNumber, balance);
		
	}
	public void withdraw(double ammount)
	{
		if(ammount > 25000)
		{
			System.out.println("Daily Limit Excceded");
		}
		else 
		{
			super.withdraw(ammount);
		}
	}
}