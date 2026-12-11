package classes;

// Inner Classes :
	//	You can define a class or interfaces inside  the another class 
	//	Inner classes can be public , private , default(Package level) , Protected and static and non static just like static and non static methods 
	//	Outer classes can be always public and default .
	//	If inner class is static you can create the object
	//		OuterclassNamw.InnerclassName();
	//		OuterclassNamw.InnerclassName obv = new OuterclassNamw.InnerclassName()  ( Non Static )
public class InnerClasses
{
	public static void main(String[] args) 
	{
		Car.Engine car = new Car().new Engine(100, 20);
		Car c = new Car("I20", car);
		System.out.println(c);
		
	}

}
class Car 
{
	public String name ;
	public Engine engine;
	public Car()
	{
	
	}
	public Car(String name, Engine engine) 
	{
		
		this.name = name;
		this.engine = engine;
	}
	@Override
	public String toString() 
	{
		return "Car [name=" + name + ", engine=" + engine + "]";
	}

	class Engine 
	{
		public int hp ;
		public double milage ;
		public Engine(int hp, double milage) 
		{
			
			this.hp = hp;
			this.milage = milage;
		}
		@Override
		public String toString() {
			return "Engine [hp=" + hp + ", milage=" + milage + "]";
		}
				
	}
	
}
