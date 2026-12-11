package linked_List;

import java.util.LinkedHashMap;
import java.util.Scanner;

public class OnlineShoppingApplication 
{
	public static void main(String[] args) 
	{
		ShoppingCard c = new ShoppingCard();
		Scanner sc = new Scanner(System.in);
		int choice ;
		
		do
		{
			System.out.println("Enter 1 to add productid , productname , price , quantity");
			System.out.println("Enter 2 to remove product id ");
			System.out.println("enter 3 to get cart");
			System.out.println("ENter 4 to get total");
			choice = sc.nextInt();
			switch (choice)
			{
			case 1->
			{
				System.out.println("ENter product id name  price and quantity");
				int id = sc.nextInt();
				sc.nextLine();
				String name = sc.nextLine();
				double price = sc.nextDouble();
				int qty = sc.nextInt();
				c.cart.put(id, new Product(id, name, price, qty));
			}
			case 2 ->
			{
				System.out.println("Enter the id which you want to remove : ");
				c.removeProduct(sc.nextInt());
			}
			case 3 ->
			{
				IO.println("Displaying....");
				c.display();
				
			}
			case 4->
			{
				IO.println(c.calculateTotalamt());
			}
			default ->System.out.println("Enter valid choice ");
			}
			
		}
		while(choice != 0);
		
		
	}

}
class Product
{
   private int productId;
   private String productName;
   private  double price;
   private int qty;
   public Product(int productId, String productName, double price, int qty) {
	super();
	this.productId = productId;
	this.productName = productName;
	this.price = price;
	this.qty = qty;
   }
   public int getProductId() {
	return productId;
   }
   public void setProductId(int productId) {
	this.productId = productId;
   }
   public String getProductName() {
	return productName;
   }
   public void setProductName(String productName) {
	this.productName = productName;
   }
   public double getPrice() {
	return price;
   }
   public void setPrice(double price) {
	this.price = price;
   }
   public int getQty() {
	return qty;
   }
   public void setQty(int qty) {
	this.qty = qty;
   }
   @Override
   public String toString() {
	return "Product [productId=" + productId + ", productName=" + productName + ", price=" + price + ", qty=" + qty
			+ "]";
   }
   
   
   

}
class ShoppingCard
{
    LinkedHashMap<Integer , Product> cart = new LinkedHashMap<Integer, Product>();
    public void addProduct(Product product)
    {
    	if(!cart.containsKey(product.getProductId()))
    	{
    		cart.put(product.getProductId(),product);
    		System.out.println("Product Added");
    	}
    	else
    	{
    		cart.get(product.getProductId()).setQty(product.getQty());
    	}
    }
    public void removeProduct(int productId)
    {
    	if(cart.containsKey(productId))
    	{
    		cart.remove(productId);
    		System.out.println("Product is added ...!");
    	}
    	else
    	{
    		System.out.println("PRoduct not available ..!");
    	}
    }
    public double calculateTotalamt()
    {
    	double total =0 ;
    	for (Product e : cart.values())
    	{
    		total =total+(e.getPrice()*e.getQty());
      		
    	}
    	return total;
    }
    
    public void display()
    {
    	if(cart.isEmpty())
    	{
    		System.out.println("Error");
    	}
    	else
    	{
    		for (Product p : cart.values())
    		{
    			System.out.println(p);
    		}
    	}
    }
    
    
    
}
