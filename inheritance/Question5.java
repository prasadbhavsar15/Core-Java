package inheritance;

import java.util.Scanner;

class User
{
	public String name ;
	public int id;
	public String department;
	
	public User(String name, int id, String department) 
	{
		super();
		this.name = name;
		this.id = id;
		this.department = department;
	}
	public void displayDetails()
	{
		System.out.println("Name : "+name);
		System.out.println("ID : "+id);
		System.out.println("Department : "+department);
	}	
	
}
class Student extends User
{
	public int marks;

	public Student(String name, int id, String department, int marks) 
	{
		super(name, id, department);
		this.marks = marks;
	}
	public void displayDetails()
	{
		super.displayDetails();
		System.out.println("marks : "+marks);
		
	}	
	public void login()
	{
		System.out.println("User Logged In..");
	}
	public void logout()
	{
		System.out.println("User Logged Out Succesfully ...");
	}
	public void writeExam()
	{
		System.out.println("Student is Writting Exam ....");
	}
}


class Teacher extends User
{
	public double salary;

	public Teacher(String name, int id, String department, double salary) 
	{
		super(name, id, department);
		this.salary = salary;
	}
	public void displayDetails()
	{
		super.displayDetails();
		System.out.println("Salary : "+salary);
	
	}	
	public void login()
	{
		System.out.println("User Logged In..");
	}
	public void logout()
	{
		System.out.println("User Logged Out Succesfully ...");
	}
	public void teachclass()
	{
		System.out.println("Teacher is Teaching....");
	}
}


class Admin extends User
{
	public String role;

	public Admin(String name, int id, String department, String role) 
	{
		super(name, id, department);
		this.role = role;
	}
	public void displayDetails()
	{
		System.out.println("Role : "+role);

	}	
	public void login()
	{
		System.out.println("User Logged In..");
	}
	public void logout()
	{
		System.out.println("User Logged Out Succesfully ...");
	}
	public void manageSystem()
	{
		System.out.println("Admin is Managing System......");
	}
}
class Librarian extends User
{
	public int bookHandles;

	public Librarian(String name, int id, String department, int bookHandles) 
	{
		super(name, id, department);
		this.bookHandles = bookHandles;
	}
	public void displayDetails()
	{
		super.displayDetails();
		System.out.println("BookHandle : "+bookHandles);
	}	
	public void login()
	{
		System.out.println("User Logged In..");
	}
	public void logout()
	{
		System.out.println("User Logged Out Succesfully ...");
	}
	public void issueBook()
	{
		System.out.println("Librarian is issuing books....");
	}

}


public class Question5 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter your name : ");
		String name = sc.nextLine();
		
		System.out.print("Enter your id :");
		int id =sc.nextInt();
		
		System.out.print("Enter your department : ");
		sc.nextLine();
		String department =sc.nextLine();
		
		System.out.println("1. Student Login");
		System.out.println("2. Teacher login");
		System.out.println("3. Admin Login");
		System.out.print("Enter a choice :");
		int choice = sc.nextInt();
		
		switch(choice)
		{
			case 1 :
			{
				System.out.println("------------------------------------------------------------");
				System.out.println("Enter marks : ");
				int marks = sc.nextInt();
				Student s1 = new Student(name, id, department, marks);
				s1.login();
				s1.displayDetails();
				s1.writeExam();
				s1.logout();
				break;
			}
			case 2 :
			{
				System.out.println("------------------------------------------------------------");
				System.out.println("Enter Salary : ");
				double salary = sc.nextInt();
				Teacher t1 = new Teacher(name, id, department, salary);
				t1.login();
				t1.displayDetails();
				t1.teachclass();
				t1.logout();
				break;
			}
			case 3:
			{
				System.out.println("------------------------------------------------------------");
				System.out.println("Enter Role : ");
				String role = sc.next();
				Admin a1 = new Admin(name, id, department, role);
				a1.login();
				a1.displayDetails();
				a1.manageSystem();
				a1.logout();
				break;
			}
			case 4: 
			{
				System.out.println("------------------------------------------------------------");
				System.out.println("Enter marks : ");
				int bookhandle = sc.nextInt();
				Librarian l1 = new Librarian(name, id, department, bookhandle);
				l1.login();
				l1.displayDetails();
				l1.issueBook();
				l1.logout();	
				break;
			}
			default : System.out.println("Enter valid choice");	
		}
	}

}
