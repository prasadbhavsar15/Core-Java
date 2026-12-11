package forloop1;

public class MinMax {

	public static void main(String[] args) 
	{
		
		int a = Integer.parseInt(IO.readln("Enter a minumum value : "));
		int b = Integer.parseInt(IO.readln("Enter a maximum value : "));
		for(;a<=b;a++)
		{
			IO.println("Given number is : "+a );
		}
	}

}
