package hasARelationship;


public class AgreegationDemo 
{
	public static void main(String[] args) 
	{
		Customer c1 = new Customer("Prasad", "Saving", 25000);
		Customer c2 = new Customer("Yash", "Saving", 5000);
		Customer c3 = new Customer("Varun", "Current", 55000);
		Bank b = new Bank("ICICI", "Mumbai", c1, c2, c3);
		b.displayDetails();
		
	}

}
class Customer
{
	String name ;
	String type;
	double balance;
	public Customer(String name, String type, double balance) 
	{
		super();
		this.name = name;
		this.type = type;
		this.balance = balance;
	}
	public void displayDetails()
	{
		System.out.println("Name :"+name);
		System.out.println("Account Type : "+type);
		System.out.println("Balance : "+balance);
	}
}
class Bank
{
	String name ;
	String place;
	Customer c1;
	Customer c2;
	Customer c3;
	public Bank(String name, String place, Customer c1, Customer c2, Customer c3) 
	{		
		this.name = name;
		this.place = place;
		this.c1 = c1;
		this.c2 = c2;
		this.c3 = c3;
	}
	
	public void displayDetails()
	{
		System.out.println("Bank Name :"+name);
		System.out.println("Address :"+place);
		System.out.println("----------------------------");
		System.out.println("Customer 1 Details :");
		c1.displayDetails();
		System.out.println("----------------------------");
		System.out.println("Customer 2 Details :");
		c2.displayDetails();
		System.out.println("----------------------------");
		 System.out.println("Customer 3 Details :");
		c3.displayDetails();
	}
	
	
}

