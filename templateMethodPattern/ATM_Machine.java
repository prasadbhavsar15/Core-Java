package templateMethodPattern;

import java.util.Scanner;

public class ATM_Machine 
{
	public static void main(String[] args) 
	{
		System.out.println("Press 1 for Withdraw");
		System.out.println("Press 2 for Deposite");
		System.out.println("Press 3 for Print Recipt");
		Scanner sc = new Scanner(System.in);
		int choice = sc.nextInt();
		if(choice==1)
		{
			ATM ob1 =new Withdraw();
			ob1.process();
		}
		if(choice==2)
		{
			ATM ob2 =new Deposite();
			ob2.process();
		}
		if(choice==3)
		{
			ATM ob3 =new CheckBalance();
			ob3.process();
		}
	}

}

abstract class ATM
{
	// template method for order of execution..
	final public void process()
	{
		insertCard();
		enterPin();
		doTransaction();
		printReceipt();
	}
	public void insertCard()
	{
		System.out.println("Card is Inserted...!! ");
	}
	public void enterPin()
	{
		System.out.println("Pin enterd pin sucessfully...!!");
	}
	abstract public void doTransaction();
	
	public void printReceipt()
	{
		System.out.println("Receipt Printed Sucessfully...!!");
	}
	
}

class Withdraw extends ATM
{

	@Override
	public void doTransaction() 
	{
		System.out.println("Ammount is Withdrawn Sucessfully...!!");
	}
	
	
}
class Deposite extends ATM
{

	@Override
	public void doTransaction() 
	{
		System.out.println("Ammout Deposited Sucuessfuly...!!");
	}
	
}
class CheckBalance extends ATM
{

	@Override
	public void doTransaction() 
	{
		System.out.println("Checked the Available Balance Successfullyy...!!");
	}
	
}
