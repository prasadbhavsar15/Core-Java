package vector;
import java.util.*;


public class VectorQuestion2 
{
	public static void main(String[] args)throws InterruptedException {
		
	
		{
			ArrayList<Integer> v = new ArrayList<Integer>();
			
			Thread t1 = new Thread( () ->
			{
				for (int i =0 ; i < 10 ;i++)
				{
					v.add(i);
					System.out.println(Thread.currentThread().getName() +" added "+i);
				}
				
			});	
			Thread t2 = new Thread( () ->
			{
				for (int i =11 ; i < 20 ;i++)
				{
					v.add(i);
					System.out.println(Thread.currentThread().getName() +" added "+i);
				}
				
			});
			Thread t3 = new Thread( () ->
			{
				for (int i =21 ; i < 30 ;i++)
				{
					v.add(i);
					System.out.println(Thread.currentThread().getName() +" added "+i);
				}
				
			});
			Thread t4 = new Thread( () ->
			{
				for (int i =31 ; i < 40 ;i++)
				{
					v.add(i);
					System.out.println(Thread.currentThread().getName() +" added "+i);
				}
				
			});
			Thread t5 = new Thread( () ->
			{
				for (int i =41 ; i < 50 ;i++)
				{
					v.add(i);
					System.out.println(Thread.currentThread().getName() +" added "+i);
				}
				
			});
			t1.start();t2.start();t3.start();t4.start();t5.start();
			t1.join();t2.join();t3.join();t4.join();t5.join();
			System.out.println("Main ended");
			
			
		}
	}
}

