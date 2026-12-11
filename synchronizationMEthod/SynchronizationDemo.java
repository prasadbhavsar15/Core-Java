package synchronizationMEthod;

public class SynchronizationDemo 
{
	public static void main(String[] args) 
	{
		Whatsaap wa = new Whatsaap();
		Mythread02 m2 = new Mythread02(wa, "Ramesh");
		Mythread02 m3= new Mythread02(wa, "Suresh");
		m2.start();
		m3.start();
		
		
	}
}
class Mythread02 extends  Thread
{
	public Whatsaap wa ;
	public String name ;
	public Mythread02(Whatsaap wa , String name ) {
		
		this.wa = wa;
		this.name = name ;
	}
	public void run()
	{
		wa.interview(name);
		
	}
}
class Whatsaap
{
	
	
	public void interview(String name )
	{
		System.out.println(name+" get ready");
		System.out.println(name+" had breakFast");
		System.out.println(name+" revising notes");
		System.out.println(name+" go to pick bus");
		
		synchronized (this) 
		{
			System.out.println(name+" entering interview room");
			System.out.println(name+" answer interviewer");
			System.out.println(name+" comming out from interview room");
			
		}
		System.out.println(name+" going bus station");
		
	}
	synchronized public void sendMessage(String name )
	{
		try
		{
			for (int i =1 ; i<=5 ;i++)
			{
				System.out.println(name+" good morning");
				Thread.sleep(1000);
			}
		}
		catch(InterruptedException e)
		{
			System.out.println(e);
		}
	}
}