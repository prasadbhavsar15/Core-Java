package synchronizationMEthod;

public class BankAccountDepositeUSingThread 
{
	public static void main(String[] args) throws InterruptedException 
	{
		BankAccount ba = new BankAccount();
		Customer1Thread t1 = new Customer1Thread(ba);
		Customer2Thread t2 = new Customer2Thread(ba);
		t1.setName("Ramesh");
		t2.setName("Suresh");
		t1.start();
		t2.start();
		t1.join();
		t2.join();
		System.out.println("Final balance is "+ ba.balance);
		
	
	}

}
class BankAccount
{
	public double balance = 1000;
	public void  deposite(double amount)
	{
		if( amount < 0 )
		{
			System.out.println("Ammount must me valid ");
		}
		else
		{
			balance +=amount;
			System.out.println(Thread.currentThread().getName()+" : Deposite ammount sucesfully : " );
		}
	}
	
	
	
}
class Customer1Thread extends Thread
{
	public BankAccount ba ;

	public Customer1Thread(BankAccount ba) 
	{
		super();
		this.ba = ba;
	}
	public void run()
	{
		ba.deposite(500);
	}
}

class Customer2Thread extends Thread
{
	public BankAccount ba ;

	public Customer2Thread(BankAccount ba) 
	{
		super();
		this.ba = ba;
	}
	public void run()
	{
		ba.deposite(700);
	}
}

















