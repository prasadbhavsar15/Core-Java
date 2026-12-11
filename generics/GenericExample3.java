package generics;

import java.util.Vector;

public class GenericExample3 
{
	public static void main(String[] args) 
	{
		Vector v = new Vector();
		v.add(10);
		v.add(20);
		v.add(30);
		v.add("Prasad");
		v.remove(3);
//		v.clear();
		v.removeAllElements();
		System.out.println(v);
		
		
		
//		Display<String> d1 = new Display<String>();
//		d1.setName("Prasad");
//		System.out.println(d1);
		
	}

}
class Display<T>
{
	private T name ;

	public T getName() {
		return name;
	}

	public void setName(T name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return "Display [name=" + name + "]";
	}
	
}