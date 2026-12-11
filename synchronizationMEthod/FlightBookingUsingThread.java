package synchronizationMEthod;

public class FlightBookingUsingThread 
{
	public static void main(String[] args) throws InterruptedException 
	{
		TicketBooking ta = new TicketBooking();
		customer1 t1 = new customer1(ta);
		customer2 t2 = new customer2(ta);
		customer3 t3 = new customer3(ta);
		t1.setName("yash");
		t2.setName("prasad");
		t3.setName("Lina");
		t1.start();t2.start();t3.start();
		t1.join();t2.join();t3.join();
		System.out.println("Total number of tickets are reamaining : "+ta.availableTicket);
		
	}

}
class TicketBooking
{
	public int availableTicket = 5;
	
	public synchronized void bookTicket(int numberoftickets)
	{
		if (numberoftickets <= availableTicket)
		{
			availableTicket -= numberoftickets;
			System.out.println(Thread.currentThread().getName()+" : Ticket booked Sucessfull...!" + numberoftickets);
		}
		else
		{
			System.out.println("Tickt not avaible");
		}
	}
}
class customer1 extends Thread
{
	public TicketBooking ta ;
	public customer1(TicketBooking ta) 
	{
		super();
		this.ta = ta;
	}
	public void run()
	{
		ta.bookTicket(1);		
	}
}
class customer2 extends Thread
{
	public TicketBooking ta ;
	public customer2(TicketBooking ta) 
	{
		super();
		this.ta = ta;
	}
	public void run()
	{
		ta.bookTicket(2);		
	}
}
class customer3 extends Thread
{
	public TicketBooking ta ;
	public customer3(TicketBooking ta) 
	{
		super();
		this.ta = ta;
	}
	public void run()
	{
		ta.bookTicket(3);		
	}
}
