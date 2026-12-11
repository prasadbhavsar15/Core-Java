package exceptionPrograms;

public class ExceptionDemo 
{
	public static void main(String[] args) 
	{
		Stackp.run();
	}
}
class Stackp
{
	public static  void run()
	{
		System.out.println("Hello...!");
		run();
	}
}
