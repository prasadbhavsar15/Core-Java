package inheritance;

import java.util.Scanner;

public class Question2 
{

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter product name : ");
		String productname = sc.nextLine();
		System.out.print("Price : ");
		int price = sc.nextInt();
		System.out.print("Quantity :");
		int qty = sc.nextInt();
		System.out.print("Discount :");
		double disc = sc.nextDouble();
		DiscountProduct d1 = new DiscountProduct(productname, price, qty, disc);
		d1.calculateTotal();
		d1.discountProduct();
		d1.displaydetails();
	}
}
class Product
{
	public String productName;
	public int price;
	public int qty;
	public int total;
	public Product(String productName, int price, int qty) 
	{
		this.productName = productName;
		this.price = price;
		this.qty = qty;
	}
	public void calculateTotal()
	{
		total = price*qty;
	}
	public void display()
	{
		System.out.println("Product Name : "+productName);
		System.out.println("Price : "+price);
		System.out.println("Quantity : "+qty);
	}
}
class DiscountProduct extends Product
{
	public double discount;
	
	public DiscountProduct(String productName, int price, int qty, double discount) 
	{
		super(productName, price, qty);
		this.discount = discount;
	}

	public double discountProduct()
	{
		return (total -(total*discount/100));
	}
	public void displaydetails()
	{
		System.out.println("==================== Your Ammount ====================");
		super.display();
		System.out.println("Discount : "+discountProduct());
		System.out.println("Total Price : "+(total - discountProduct()));
	}
}