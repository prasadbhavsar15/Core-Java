package methodProblems;

public class Withretrunttype 
{
	public static int getpi()
	{
		System.out.println("Hello");
		int i =1;
		if(i<0)
		{
			return 4;
		}
		System.out.println("bye");
		return 0;
	}
	public static void main(String[] args) 
	{
		System.out.println(getpi());
		
	}

}
