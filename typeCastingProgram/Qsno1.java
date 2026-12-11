package typeCastingProgram;

public class Qsno1 
{
	public static void main(String[] args) 
	{
		CardPayment pr = new CardPayment();
		Payment p1 = new Payment();	
		pr.processPayement(p1);
		UpiPayment p2 = new UpiPayment();
		pr.processPayement(p2);
		CashPayment p3 = new CashPayment();
		pr.processPayement(p3);
		NetBankingPayment p4= new NetBankingPayment();
		pr.processPayement(p4);
	}
}
class CardPayment extends Payment
{
	void pay()
	{
		System.out.println("Payment done using card");
	}
	void entetPin()
	{
		System.out.println("Pin verified");
	}
}
class UpiPayment extends Payment
{
	void pay()
	{
		System.out.println("Payment done using card");
	}
	void qrCode()
	{
		System.out.println("QR Code Scanned");
	}
	
}
class CashPayment extends Payment
{
	void pay()
	{
		System.out.println("Payment done using card");
	}
	void countCash()
	{
		System.out.println("Cash Counted Sucessfuly");
	}
}
class NetBankingPayment extends Payment
{
	void pay()
	{
		System.out.println("Payment done using card");
	}
	void loginBank()
	{
		System.out.println("Logged into bank Account");
	}
}

class Payment
{
	void processPayement(Payment p)
	{
		if ( p instanceof CashPayment)
		{
			 CashPayment c = (CashPayment) p;
			 c.pay();
			 c.countCash();
		}
	}
	
}
