package vector;

import java.util.*;

public class VectorQuestion4 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		Vector<BankAccount> v = new Vector<BankAccount>();
		System.out.println("Enter how many members");
		int choice = sc.nextInt();
		for (int i =0 ; i<choice ; i++)
		{
			v.add(new BankAccount(sc.nextInt(), sc.next(), sc.nextDouble()));
		}
		BankAccount firstaccount = v.get(0);
		firstaccount.deposite(2000);
		firstaccount.withdraw(500);
		
		for(BankAccount e: v)
		{
			e.displaydettails();
			System.out.println();
		}
		
		
	}
}
class BankAccount
{
	private int accountNo;
	private String holderName;
	private double balance;
	public BankAccount(int accountNo, String holderName, double balance) 
	{
		super();
		this.accountNo = accountNo;
		this.holderName = holderName;
		this.balance = balance;
	}
	
	public void deposite(double amt)
	{
		if(amt >=0 ){
			System.out.println("Ammount "+amt+" creadited");
			balance +=amt;
		}else{
			System.out.println("Invalid Ammount for deposite");
		}
	}
	public void withdraw(double amt)
	{
		if(amt <=0  && amt >=balance){
			System.out.println("Invalid Ammount");
			
		}else{
			System.out.println("ammount withdrawal "+amt+" Sucesfully");
			balance -= amt ;
		}
	}
	public void displaydettails()
	{
		System.out.println("Account No :"+accountNo);
		System.out.println("Account holder name : "+holderName);
		System.out.println("Available Balance :"+balance);
	}
	
	
}
