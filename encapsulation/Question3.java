package encapsulation;

import java.util.Scanner;

public class Question3 
{
	public static void main(String[] args) 
	{
		
		Scanner sc = new Scanner(System.in);
		int id = sc.nextInt();
		sc.nextLine();
		String name  = sc.nextLine();
		int marks = sc.nextInt();
		int newmarks = sc.nextInt();
		ExamPortal e1= new ExamPortal(id, name, marks);
		e1.displayDetails();
		e1.setmarks(newmarks);
		System.out.println("New Marks : "+e1.getmarks());
	}
	

}
class StudentAccount
{
	private int studID;
	private String studName;
	private int marks;
	
	public StudentAccount(int studID, String studName, int marks) 
	{
		this.studID = studID;
		this.studName = studName;
		this.marks = marks;
	}
	
	public int getstudID()
	{
		return studID;
	}
	public String getstudName()
	{
		return studName;
	}
	public int getmarks()
	{
		return marks;
	}
	public void setmarks(int newmarks)
	{
		if(newmarks > 0 && newmarks <= 100)
		{
			this.marks = newmarks;
		}
		else
		{
			System.out.println("Invalid marks ..");
		}
	}
	public void displayDetails()
	{
		System.out.println("ID :"+studID);
		System.out.println("Name :"+studName);
		System.out.println("Actual marks :"+marks);
	}
	
}

class ExamPortal extends StudentAccount
{

	public ExamPortal(int studID, String studName, int marks) 
	{
		super(studID, studName, marks);
	}
	public void setmarks(int newmarks)
	{
		if (newmarks >= 100)
		{
			System.out.println("Marks cannot Exceed 100");
		}
		else 
		{
			super.setmarks(newmarks);
		}
	}
	
}
