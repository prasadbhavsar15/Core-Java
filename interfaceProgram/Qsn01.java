package interfaceProgram;

public class Qsn01
{
	public static void main(String[] args) 
	{
		CreditCard c1 = new CreditCard();
		DebitCard d1 = new DebitCard();
		UPI u1 = new UPI();
		c1.generateOTP();
		c1.pay();
		c1.checkBal();
		u1.pin();
		u1.pay();
		
		u1.checkBal();
	}
}
interface Requirement
{
	void pay();
	void checkBal();
	
}
interface Requirement1
{
	void generateOTP();
}
class CreditCard implements Requirement , Requirement1
{

	@Override
	public void generateOTP()
	{
		System.out.println("OTP Generated...");
	}

	@Override
	public void pay() 
	{
		System.out.println("Payment Done...");
		
	}

	@Override
	public void checkBal() 
	{
		System.out.println("Balance fetch Sucessfully...");
	}
}
class DebitCard implements Requirement , Requirement1
{

	@Override
	public void generateOTP() 
	{
		System.out.println("OTP generated Successfully...");		
	}

	@Override
	public void pay() 
	{
		System.out.println("Payment Done Sucessfully...");
		
	}

	@Override
	public void checkBal() 
	{
		System.out.println("Balance Fetch Sucessfully...");
		
	}
}
class UPI implements Requirement
{

	@Override
	public void pay() 
	{
		
		System.out.println("Payment Done via UPI...");
		
	}

	@Override
	public void checkBal() 
	{
		System.out.println("Balance Checked...");
		
	}
	
	public void pin()
	{
		System.out.println("Pin Enterd Sucessfully...");
	}
	
}
