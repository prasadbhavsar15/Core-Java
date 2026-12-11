package synchronizationMEthod;

public class DeamonThreadProgram 
{
	public static void main(String[] args) 
	{
		MyThread m = new MyThread();
		m.setDaemon(true);
		m.start();
		for (int i =1 ; i<100;i++)
		{
			System.out.println(Thread.currentThread().getName() +" : "+i);
		}
		
	}
}

class MyThread extends Thread
{
	public void run()
	{
		for (int i =100 ; i<1000;i++)
		{
			System.out.println(Thread.currentThread().getName() +" : "+i);
		}
	}
}