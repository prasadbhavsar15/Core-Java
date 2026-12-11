package hasARelationship;

public class AssociationDemo 
{
	public static void main(String[] args) 
	{
		
		Pen p = new  Pen("Renold", "Black", "Gell", 50);
		Student s = new Student("Prasad", 21, 23, p);
		s.displayDetails();
	}

}

class Student
{
	String name ;
	int age;
	int rollNo;
	Pen pen ;
	public Student(String name, int age, int rollNo, Pen pen) 
	{
		this.name = name;
		this.age = age;
		this.rollNo = rollNo;
		this.pen = pen;
	}
	public void displayDetails()
	{
		System.out.println("Name        : "+name);
		System.out.println("Age         : "+age);
		System.out.println("Roll NO     : "+rollNo);
		System.out.println();
		System.out.println("Pen details : ");
		System.out.println();
	    pen.displayDetails();
	}
	
	
}

class Pen 
{
	String brand;
	String color ;
	String type ;
	double price;
	public Pen(String brand, String color, String type, double price) 
	{
		this.brand = brand;
		this.color = color;
		this.type  = type;
		this.price = price;
	} 
	public void displayDetails()
	{
		System.out.println("Brand : "+brand);
		System.out.println("color : "+color);
		System.out.println("type  : "+type);
		System.out.println("price : "+price);
	}
	
	
}