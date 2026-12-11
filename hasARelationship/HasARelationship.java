package hasARelationship;

public class HasARelationship 
{
	public static void main(String[] args) 
	{
		Engine e = new Engine("Petrol", 125);
		Bike b = new Bike("Hero", "Black", 125, e);
		b.display();
		
	}

}
class Bike 
{
	String company ;
	String color ;
	double topSpeed;
	Engine engine;
	public Bike(String company, String color, double topSpeed, Engine engine) 
	{
		this.company = company;
		this.color = color;
		this.topSpeed = topSpeed;	
		this.engine = engine;
	}
	
	public void display()
	{
		System.out.println("Compnay : "+company);
		System.out.println("Color : "+color);
		System.out.println("Top Speed : "+topSpeed);
		System.out.println();
		System.out.println("Engine Details : ");
		engine.displayDetails();
	}
	
}
class Engine 
{
	String fueltype;
	double cc;
	public Engine(String fueltype, double cc) {
		super();
		this.fueltype = fueltype;
		this.cc = cc;
	}
	
	public void displayDetails()
	{
		System.out.println();
		System.out.println("Fuel Type : "+fueltype);
		System.out.println("Engine capacity : "+cc);
	}
	
}
