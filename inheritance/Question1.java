package inheritance;

import java.util.Scanner;

public class Question1 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a dog breed :");
		String name = sc.nextLine();
		int age = sc.nextInt();
		sc.nextLine();
		String breed = sc.nextLine();
		Dog d1 = new Dog(name ,age, breed);
		d1.displayDetails();
		d1.eat();
		d1.bark();
	}
}

// Create class Animal.
class Animal
{
	// step 01 : Declare static and non static variable.
	public String name ;
	public int age ;
	// step 02 : initialize non static variable using constructor.
	public Animal(String name, int age) 
	{
		this.name = name;
		this.age = age;
	}
	// Step 03 : write any method if any required.
	public void displayDetails()
	{
		System.out.println("Name : "+name);
		System.out.println("Age : "+age);
	}
	public void eat ()
	{
		System.out.println("Eating Food");
	}
	
}
class Dog extends Animal
{
	public String breed;

	public Dog(String name, int age, String breed) 
	{
		super(name, age);
		this.breed = breed;
	}
	public void displayDetails()
	{
		super.displayDetails();
		System.out.println("Breed :"+breed);
	}
	public void bark()
	{
		System.out.println("Dog is Barking");
	}
}