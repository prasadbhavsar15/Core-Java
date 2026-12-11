package hashtable;

import java.util.*;

public class HashCodeQuesWithOOPS2 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		Library l = new Library();
		System.out.print("Enter Number of books :"); int number = sc.nextInt();
		
		for (int i = 0 ; i < number ; i++)
		{
			System.out.print("Enter Book Data "+(i+1)+" :");
			int id = sc.nextInt();
			sc.nextLine();
			String name = sc.nextLine();
			int qty = sc.nextInt();
			l.addBooks(new Book(id, name, qty));
		}
		System.out.print("Do you want update Book 1/0 :");
		int choice = sc.nextInt(); 
		if (choice ==1)
		{
			
			l.updateQty(sc.nextInt() , sc.nextInt());
		}
		System.out.print("Enter Book id to display Details : ");
		l.displayBook(sc.nextInt());
		
	}

	
}

class Library
{
	Hashtable<Integer, Book> library = new Hashtable<Integer, Book>();
	
	public void addBooks(Book b )
	{
		library.put(b.getBookID(), b);
		System.out.println("Added Sucessfully");
	}
	public void updateQty(int id , int qty)
	{
		if(library.containsKey(id))
		{
			library.get(id).setQty(qty);
			System.out.println("Quantity Updated sucessfully");
		
		}
		else
		{
			System.out.println("Book not Found");
		}
	}
	public void displayBook(int id )
	{
		System.out.println(library.get(id));
		
	}
}
class Book
{
	private int BookID ;
	private String BookName;
	private int qty ;
	public Book(int bookID, String bookName, int qty) 
	{
		super();
		BookID = bookID;
		BookName = bookName;
		this.qty = qty;
	}
	public int getBookID() {
		return BookID;
	}
	public void setBookID(int bookID) {
		BookID = bookID;
	}
	public String getBookName() {
		return BookName;
	}
	public void setBookName(String bookName) {
		BookName = bookName;
	}
	public int getQty() {
		return qty;
	}
	public void setQty(int qty) {
		this.qty = qty;
	}
	@Override
	public String toString() {
		return "Book [BookID=" + BookID + ", BookName=" + BookName + ", qty=" + qty + "]";
	}
	
}
