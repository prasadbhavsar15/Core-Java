package staticAndnonStaticBlock;

public class Demo 
{
	public static void main(String[] args) 
	{
		System.out.println("Bye");
		Demo d1= new Demo();
		d1.run();
	}
	
	public void run()
	{
		System.out.println("Run Fast");
	}
	
	static 
	{
		System.out.println("hello");
	}

}
