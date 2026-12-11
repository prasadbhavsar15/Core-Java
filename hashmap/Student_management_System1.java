package hashmap;

import java.util.LinkedHashMap;
import java.util.Scanner;

public class Student_management_System1 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		AttendanceManagement a = new AttendanceManagement();
		int choice =0;
		do
		{
			System.out.println("1. Add Register");
			System.out.println("2. Update Sendance");
			System.out.println("3. Search Student");
			System.out.println("5. Display all Student");
			System.out.println("4. display Count of the student");
			System.out.println("6. Exit..");
			choice = sc.nextInt();
			
			switch (choice)
			{
				case 1->
				{
					System.out.println("Enter student details  id , name attendance marks");
					int id = sc.nextInt();
					sc.nextLine();
					String name = sc.nextLine();
					String attendance = sc.nextLine();
					a.markAttendance( new Student(id, name, attendance));
				}
				case 2 ->
				{
					System.out.println("Enter id and status ");
					int id = sc.nextInt();
					sc.nextLine();
					String status = sc.nextLine();
					a.udpdateAttendance(id, status);
					
				}
				case 3 ->
				{
					System.out.println("Enter id :");
					int id = sc.nextInt();
					System.out.println( a.searchStudent(id));
					
				}
				case 4 ->
				{
					a.display();
				}
				case 5->
				{
					System.out.println(a.countPresent());
				}
				case 6 ->
				{
					System.out.println("System Exit..");
					System.exit(0);
				}
			
			
			}
			
			
		}
		while(choice !=6);
			
			
		
	}
	
}
class Person
{
	 int personId;
	 String personName;
	public Person(int personId, String personName) {
		super();
		this.personId = personId;
		this.personName = personName;
	}
	public int getPersonId() {
		return personId;
	}
	public void setPersonId(int personId) {
		this.personId = personId;
	}
	public String getPersonName() {
		return personName;
	}
	public void setPersonName(String personName) {
		this.personName = personName;
	}
	@Override
	public String toString() {
		return "Person [personId=" + personId + ", personName=" + personName + "]";
	}
}
class Student extends Person
{
	 String attendance ;

	public Student(int personId, String personName, String attendance) {
		super(personId, personName);
		this.attendance = attendance;
	}

	public String getAttendance() {
		return attendance;
	}

	public void setAttendance(String attendance) {
		this.attendance = attendance;
	}

	@Override
	public String toString() {
		return super.toString()+" , Student [attendance=" + attendance + "]";
	}		
}
class AttendanceManagement
{
	LinkedHashMap<Integer, Student> map = new LinkedHashMap<Integer, Student>();
	public void markAttendance(Student s)
	{
		
			map.put(s.personId, s);
			System.out.println("Person details Added Sucesfully");
		
	}
	public void udpdateAttendance(int id , String Status)
	{
		if(map.containsKey(id))
		{
			map.get(id).setAttendance(Status);			
		}
		
	}
	public Student searchStudent(int id)
	{
		return map.get(id);
		
	}
	public void display()
	{
		for (Student std : map.values())
		{
			System.out.println(std.getPersonName()+" "+std.getAttendance());
		}	
	}
	public int countPresent()
	{
		int count =0;
		for (Student std : map.values())
		{
			if(std.getAttendance().equals("Present"))
			{
				count++;
			}
		}
		return count;
	}
}
