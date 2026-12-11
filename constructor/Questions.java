package constructor;

import java.util.Scanner;

public class Questions 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Bookname , Author name and Price one by one");
		String bookname = sc.nextLine();
		String authorname = sc.nextLine();
		Double price = sc.nextDouble();
		Book b1 = new Book(bookname , authorname , price);
		b1.displayBookInfo();
		b1.issueBook();

	} 
}
class Book
{
	//step 1 = declare a variables 
	public String bookName;
	public String authorName;
	public double price;
	// initalize non- static variables with the help of constructor 
	public Book( String bookName , String authorName , double price)
	{
		this.bookName = bookName;
		this.authorName =authorName;
		this.price = price;
	}
	 public void displayBookInfo()
	 {
		 System.out.println("Book Name : "+bookName);
		 System.out.println("Author Name : "+authorName);
		 System.out.println("Price : "+price);
	 }
	 public void issueBook()
	 {
		 System.out.println("Book Issued Succesfully.."+bookName);
	 }
}
