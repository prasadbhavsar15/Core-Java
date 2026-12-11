 package templateMethodPattern;

public class DrinkSystem 
{
	public static void main(String[] args) 
	{
		System.out.println("For Making Tea \n");
		Drink d1 = new  Tea();
		d1.makeDrink();
		System.out.println("For Making Coffee \n");
		Drink d2 = new Coffee();
		d2.makeDrink();
	}

}
abstract class Drink
{
	
	// template method provides a proper order for method calls..
	// template method Should be Final 
	//Why? .. So that Subclass wont't Override.. 
	final void makeDrink()  // Template Method Pattern ..
	{
		boilwater();
		addMainItem();
		pourIntoCup();
		addExtra();
	}	
	abstract public void boilwater();
	abstract public void addMainItem();
	abstract public void pourIntoCup();
	abstract public void addExtra();
}

class Tea extends Drink
{

	@Override
	public void boilwater() 
	{
		System.out.println("1.Boiling Watter ");
	}

	@Override
	public void addMainItem() 
	{
		System.out.println("2.Add Tea Powder");
	}

	@Override
	public void pourIntoCup() 
	{
		System.out.println("3.Drinked Poured into the cup");
			
	}

	@Override
	public void addExtra() 
	{
		System.out.println("4.Adding Extra Suger\n");		
	}
	
}

class Coffee extends Drink
{

	@Override
	public void boilwater() 
	{
		System.out.println("1.Boiling Watter ");
	}

	@Override
	public void addMainItem() 
	{
		System.out.println("2.Add Coffee Powder");
		System.out.println("2.A.Add Milk Powder");
	}

	@Override
	public void pourIntoCup() 
	{
		System.out.println("3.Drinked Poured into the cup");
			
	}

	@Override
	public void addExtra() 
	{
		System.out.println("4.Adding Extra Suger\n");		
	}
	
}

