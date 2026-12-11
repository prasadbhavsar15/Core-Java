package arrayList;
import java.util.*;

public class Student_Management_System 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		ArrayList<Student> listOfStudent = new ArrayList<Student>();
		System.out.println("Enter number of student in class : ");
		int noOfStud = sc.nextInt();
		for( int i =0 ; i < noOfStud;i++)
		{
			System.out.println("Enter Student Details (Id , Name , Marks) : ");
			int id = sc.nextInt();
			sc.nextLine();
			String name = sc.nextLine();
			double marks = sc.nextInt();
			listOfStudent.add(new Student(id, name, marks));
		}
		
//		Collections.sort(listOfStudent , new ComparatorD());
		Collections.sort(listOfStudent, (Student o1,Student o2) ->
		{
			if(o1.studMarks==o2.studMarks)
			{
				return o1.studID-o2.studID;
			}
			else
			{
				return (int)(o1.studMarks - o2.studMarks );
			}
		});	
		for( Student e : listOfStudent)
		{
			
			System.out.println(e);
			
		}
		
	
	}
}
//class ComparatorD implements Comparator<Student>
//{
//
//	@Override
//	public int compare(Student o1, Student o2) 
//	{
//		if(o1.studMarks == o2.studMarks)
//		{
//			return o1.studID - o2.studID ;
//		}
//		return (int) (o1.studMarks - o2.studMarks);
//	}
//	
//}

class Student
{
	int studID ;
	String studName;
	double studMarks;
	public Student(int studID, String studName, double studMarks)
	{
		super();
		this.studID = studID;
		this.studName = studName;
		this.studMarks = studMarks;
	}
	public String calculateMarks()
	{
		return (studMarks <=40) ? "Fail" : "Pass";
	}
	
	@Override
	public String toString() {
		return "Student [studID=" + studID + ", studName=" + studName + ", studMarks=" + studMarks + "]";
	}
	public void displayDetails()
	{
		System.out.println("ID : "+this.studID+"\nName : "+this.studName+"\nMarks : "+this.studMarks +"\nResult : "+calculateMarks());
	}
	
	
}
