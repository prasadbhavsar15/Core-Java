package vector;

import java.util.Scanner;
import java.util.Vector;

public class VectorQUestion5 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner (System.in);
		Vector<Book> v = new Vector();
		System.out.println("Enter how many Books");
		int choice = sc.nextInt();
		for (int i =0 ; i<choice ; i++)
		{
			System.out.println("Enter details book"+i);
			int bookid = sc.nextInt();
			sc.nextLine();
			String title = sc.nextLine();
			String nauthor = sc.nextLine();
			v.add( new Book(bookid, title, nauthor));
		}
		System.out.println("Enter Book ID Which Book Do You Want ..");
		int  borrowid = sc.nextInt();
		for (Book e:v)
		{
			if (borrowid ==e.bookId && e.available)
			{
				if (e.available)
				{
					System.out.println("Book is Available" + e.bookId);
					e.borrowBook();
				}
			}
			else
			{
				System.out.println("\nBook is not Available"+e.bookId);
			}
		}
		
		for (Book e: v)
		{
			e.displaybook();
			System.out.println();
			
		}
		
		
	}

}
class Book
{
	public int bookId;
	public String title;
	public String author;
	public boolean available = true;
	public Book(int bookId, String title, String author) 
	{
		super();
		this.bookId = bookId;
		this.title = title;
		this.author = author;
	}
	public boolean borrowBook()
	{
		if(available)
		{
			available =false;
			
			return true;
		}
		else
		{
			return false;
		}
	}
	public void displaybook()
	{
		System.out.println("Book ID :"+bookId);
		System.out.println("Book Title : "+title);
		System.out.println("Author : "+author);
//		System.out.println("Status : "+available);
	}
	
	
}
