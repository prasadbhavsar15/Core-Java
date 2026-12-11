package synchronizationMEthod;


// object level Locks
// class level lock using this keyword  
// 


public class LevelsOfLocks
{
	public static void main(String[] args) 
	{
		Employee emp = new Employee();
//		Employee emp1 = new Employee();
		ThreadX t1 = new ThreadX(emp);
		ThreadY t2 = new ThreadY(emp);
		t1.setName("Fawaz");
		t2.setName("Tauqeer");
		t1.start();t2.start();
		
	}

}
class ThreadX extends Thread
{
	public Employee emp;

	public ThreadX(Employee emp) {
		super();
		this.emp = emp;
	}
	public void run()
	{
		emp.demo();
	}
}
class ThreadY extends Thread
{
	public Employee emp;

	public ThreadY(Employee emp) {
		super();
		this.emp = emp;
	}
	public void run()
	{
		emp.demo();
	}
}



 class Employee
{
	 public  void demo()
	{
		try 
		{
			for(int i =0 ; i<=5 ;i++)
			{
				System.out.println(Thread.currentThread().getName() +" : "+i);
				
					Thread.sleep(1000);
			} 
			synchronized (this) 
			{			
			
				for(int i =21 ; i<=25 ;i++)
				{
					System.out.println(Thread.currentThread().getName() +" : "+i);
					
						Thread.sleep(1000);
				}
			}
		}
			catch (InterruptedException e) 
			{
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	}
	
	
	 public void fast ()
	{
		try 
		{
			for(int i =100; i<=105 ;i++)
			{
				System.out.println(Thread.currentThread().getName() +" : "+i);
				
					Thread.sleep(1000);
			} 
		}
			catch (InterruptedException e) 
			{
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	

}