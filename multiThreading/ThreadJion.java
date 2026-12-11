package multiThreading;

public class ThreadJion 
{
	public static void main(String[] args) throws InterruptedException 
	{
		
		MyRunnable5 m5 = new MyRunnable5(Thread.currentThread());
		Thread t = new Thread(m5);
		t.start();
		System.out.println("main Thread Wiats for t1 thread");
		t.join();
		for (int i =0 ; i <= 100 ; i++)
		{
			System.out.println(i);
		}
		
	}

}

class MyRunnable5 implements Runnable
{
	Thread mt;

	public MyRunnable5(Thread mt)
	{
		
		super();
		this.mt = mt;
	}
	public void run()
	{
		System.out.println("I am Waiting");
		try 
		{
			mt.join();
			for (int i = 101 ; i< 200 ;i++)
			{
				System.out.println(i);
			}
			System.out.println("Exceuted.........");
		} catch (InterruptedException e) 
		{
			
			e.printStackTrace();
		}

		
	}
	
}