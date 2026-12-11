package methodProblems;

public class LocalGlobalVariables 
{

	public static int k = 10;
	public static void main(String[] args) 
	{

		System.out.println(k);
		run();  
	}
	public static void run()
	{
		System.out.println(k);
		
	}

}
