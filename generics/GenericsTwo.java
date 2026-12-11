package generics;

public class GenericsTwo 
{
	public static void main(String[] args) 
	{
		StorageBox <Integer> s1 = new StorageBox<Integer>();
		s1.setItem(10);
		StorageBox <String> s2 = new StorageBox<String>();
		s2.setItem("Prasad");
		StorageBox <Double> s3 = new StorageBox<Double>();
		s3.setItem(10.5);
		System.out.println(s1 +"\n"+s2+"\n"+s3);
		
		
	}

}
class StorageBox<t>
{
	private t item ;

	public t getItem()
	{
		return item;
	}

	public void setItem(t item) 
	{
		this.item = item;
	}

	@Override
	public String toString() 
	{
		return "StorageBox [item=" + item + "]";
	}
	
	
	
}
