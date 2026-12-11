package synchronizationMEthod;

public class SynchronizedBlock 
{
	public static void main(String[] args) throws InterruptedException 
	{
		MyThread15 m15 = new MyThread15();
		m15.start();
		System.out.println("Main thread wait for t thread ");
		synchronized (m15) 
		{
			m15.wait(2000);
		}
		for ( int i =101 ; i<=200 ;i++)
		{
			System.out.println(i);
		}
		
	}

}
class MyThread15 extends Thread
{
	public void run()
	{
		try
		{
			for (int i=0 ; i<=10  ; i++)
			{ 
				System.out.println(i);
				if(i==5)
				{
					synchronized (this) 
					{
						System.out.println("T Thread notify the waiting thread (main thread");
						notify();
					}
				}
				Thread.sleep(1000);
			}
		}
		catch(InterruptedException e)
		{
			System.out.println(e.getMessage());			
		}
	}
}