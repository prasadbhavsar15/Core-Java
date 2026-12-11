package generics;

public class GenericExample 
{
	public static void main(String[] args)
	{
		
	
		MyArray ob = new MyArray();
		
		ob.add("Prasad");
		System.out.println(ob);
	}

	

}
class MyArray<t>
{
	
	public void add (t value)
	{
		System.out.println("Given vaue is : "+value);
	}
}
