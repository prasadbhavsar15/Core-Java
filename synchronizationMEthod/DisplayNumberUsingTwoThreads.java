package synchronizationMEthod;

public class DisplayNumberUsingTwoThreads 
{
	public static void main(String[] args) 
	{
		Thread03 t3 = new Thread03();
		Thread04 t4 = new Thread04();
		t3.setName("Thread one");
		t4.setName("Thread Two");
		t3.start();
		t4.start();
	}
}
class Thread03 extends Thread
{
	public void run()
	{
		for(int i =0 ; i<=5 ; i++)
		{
			System.out.println(Thread.currentThread().getName() +" : "+i);
		}
	}
}
class Thread04 extends Thread
{
	public void run()
	{
		for(int i =6 ; i<=10 ; i++)
		{
			System.out.println(Thread.currentThread().getName() +" : "+i);
		}
	}
}

