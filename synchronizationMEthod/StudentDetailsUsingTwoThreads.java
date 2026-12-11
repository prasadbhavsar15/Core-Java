package synchronizationMEthod;

public class StudentDetailsUsingTwoThreads 
{
	public static void main(String[] args) 
	{
		Student s = new Student(101,"prasad","IT");
	
		StudentDetailsThread t1 = new StudentDetailsThread(s);
		CourseDetailsThread t2 = new CourseDetailsThread(s);
		t1.start();
		t2.start();
		
	}

}
class Student
{
	public int id ;
	public String name;
	public String course;
	public Student(int id, String name, String course) 
	{
		super();
		this.id = id;
		this.name = name;
		this.course = course;
	}
}
class StudentDetailsThread extends Thread
{
	public Student s;
	public StudentDetailsThread(Student s) 
	{
		this.s = s;
	}
	public void run()
	{
		System.out.println("Student id : "+s.id);
		System.out.println("Studet name : "+s.name);
		
	}
}
class CourseDetailsThread extends Thread
{
	public Student s;
	public CourseDetailsThread(Student s) 
	{
		this.s = s;
	}
	public void run()
	{
		System.out.println("Course name  : "+s.course);
		
	}
}