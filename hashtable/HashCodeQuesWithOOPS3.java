package hashtable;

import java.util.*;

public class HashCodeQuesWithOOPS3 
{
	public static void main(String[] args) 
	{
		Hostpital h = new Hostpital();
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter how many patient in hostpital : ");
		int numberofPatient = sc.nextInt();
		
		for ( int i = 0 ; i < numberofPatient ; i++)
		{
			int patientId = sc.nextInt();
			sc.nextLine();
			String name = sc.nextLine() ;
			int age = sc.nextInt();
			sc.nextLine();
			String disease = sc.nextLine();
			h.registerPatient(patientId, new Patient(patientId, name, age, disease));
		}
		System.out.println("Enter for update disease");
		if ( sc.nextInt() == 1)
		{
			h.updateDisease(sc.nextInt(), sc.next());
		}
		System.out.println("Enter display id : ");
		h.displayPatient(sc.nextInt());
		
	}
}
class Hostpital
{
	Hashtable<Integer, Patient> hostpital = new Hashtable<Integer, Patient>();
	
	public void registerPatient (int id , Patient p)
	{
		hostpital.put(p.getPatientId(), p);
		System.out.println("Sucessfully Added Patient ...!");
	}
	public void updateDisease(int id , String disease )
	{
		hostpital.get(id).setDisease(disease);
		System.out.println("disease Update Sucessfull...!");
	}
	public void displayPatient(int id)
	{
		System.out.println(hostpital.get(id));
	}
	
	
}


class Patient
{
	private  int patientId;
	private String name ;
	private int age ;
	private String disease ;
	public Patient(int patientId, String name, int age, String disease) {
		super();
		this.patientId = patientId;
		this.name = name;
		this.age = age;
		this.disease = disease;
	}
	public int getPatientId() {
		return patientId;
	}
	public void setPatientId(int patientId) {
		this.patientId = patientId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getDisease() {
		return disease;
	}
	public void setDisease(String disease) {
		this.disease = disease;
	}
	@Override
	public String toString() {
		return "Patient [patientId=" + patientId + ", name=" + name + ", age=" + age + ", disease=" + disease + "]";
	}
	
	
	
}
