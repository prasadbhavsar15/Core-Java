//package multiThreading;
//
//public class Demo 
//{
//	public static void main(String[] args) throws InterruptedException
//	{
//		MyRunnable m = new MyRunnable();
//		m.start();
//		MyRunnable1 m1 = new MyRunnable1();
//		m1.start();
//		for ( int i =1 ; i<=5 ; i++)
//		{
//			
//			System.out.print("Hello ");
//			System.out.println();
//			Thread.sleep(2000);
//		}
//		
//	}
//}
//
//class MyRunnable extends Thread
//{
//
//	@Override
//	public void run()
//	{
//		for ( int i =1 ; i<=5 ; i++)
//		{
//			System.out.print("Bye ");
//			System.out.println();
//			try
//			{
//				Thread.sleep(2000);
//			}
//			catch(InterruptedException e)
//			{
//				System.out.println(e);
//			}
//		}
//		
//	}
//	
//}
//class MyRunnable1 extends Thread
//{
//
//	@Override
//	public void run()
//	{
//		for ( int i =1 ; i<=5 ; i++)
//		{
//			System.out.print("hii ");
//			System.out.println();
//			try
//			{
//				Thread.sleep(1000);
//			}
//			catch(InterruptedException e)
//			{
//				System.out.println(e);
//			}
//		}
//		
//	}
//	
//}