package constructor;



public class Student
{
	public static void main(String[] args) 
	{
		System.out.println("-----------------------------------------------");
		StudentMain s1 = new StudentMain("Rahul", 101, "Java");
		s1.displayDetails();
		System.out.println("-----------------------------------------------");
		StudentMain s2 = new StudentMain("Prasad", 102, "python" , 70);
		s2.displayDetails(); 
		System.out.println("-----------------------------------------------");
		StudentMain s3 = new StudentMain("anil", 103, "python" , 70 , 'D');
		s3.displayDetails(); 
		
		
	}
}
class StudentMain
{
	public String name ;
	public int rollNumber;
	public String course;
	public int marks ;
	public char grade;
	
	public StudentMain(String name, int rollNumber, String course) 
	{
		this.name = name;
		this.rollNumber = rollNumber;
		this.course = course;
		this.grade = '-';
	}
	public StudentMain(String name, int rollNumber, String course , int marks) 
	{
		this(name , rollNumber , course);
		this.marks = marks;
		calculateGrade();
	}
	public StudentMain(String name, int rollNumber, String course , int marks , char grade) 
	{
		this(name , rollNumber ,course , marks);
		this.grade = grade;
		calculateGrade(); 
	}
	public void calculateGrade()
	{
		if(marks >= 90 && marks <=100)
		{
			grade = 'A';
		}
		else if ( marks >= 75 && marks <=89)
		{
			grade = 'B';
		}
		else if ( marks >= 60 && marks <=74)
		{
			grade = 'C';
		}
		else if ( marks >= 40 && marks <=59)
		{
			grade = 'D';
		}
		else if ( marks <=89)
		{
			grade = 'F';
		}
	}
	public void displayDetails()
	{
		System.out.println("Name : "+name);
		System.out.println("Roll Number : "+rollNumber);
		System.out.println("Course : "+course );
		System.out.println("Marks : "+marks);
		System.out.println("Grade : "+grade);
	}
	
}
