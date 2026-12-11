package multiThreading;

public class IntruptMethod 
{
	public static void main(String[] args) 
	{
		
	
		MyThread01  m = new MyThread01();
		Thread t = new Thread(m);
		t.start();
		t.interrupt();
		for (int i =101 ; i<=200 ; i++)
		{
			System.out.println(i);
		}
	}
}

class MyThread01 extends Thread
{
	
	public void run()
	{
		try
		{
			for (int i =0 ; i<=100 ; i++)
			{
				System.out.println(i);
				Thread.sleep(2000);
			}
		}
	
		catch(InterruptedException e)
		{
			System.out.println("Thread Interupted");
		}
	}
}
