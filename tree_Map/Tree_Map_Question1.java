package tree_Map;

import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Tree_Map_Question1 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		PerformanceManager p = new PerformanceManager();
		
		int n = sc.nextInt();
		for(int i =0; i<n; i++)
		{
			int id = sc.nextInt();
			sc.nextLine();
			
			String name = sc.nextLine();
			String dept = sc.nextLine();
			double score = sc.nextDouble();
			double annBonus = sc.nextDouble();
			p.addEmployee(new Employee(id, name, dept, score), annBonus);
		}
		p.displayeEmp();
		p.highestPerformanceScore();
		p.lowestPerformanceScore();
		p.avgPerformance();
		p.secondhighestPerformanceScore();
		p.highestAnnualBonus();
	}
}
class Employee implements Comparable<Employee>
{
	private int empid ;
	private String empName;
	private String empDepartment;
	private double empPerformance;
	public Employee(int empid, String empName, String empDepartment, double empPerformance){
		super();
		this.empid = empid;
		this.empName = empName;
		this.empDepartment = empDepartment;
		this.empPerformance = empPerformance;
	}
	public int getEmpid() {
		return empid;
	}
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public String getEmpDepartment() {
		return empDepartment;
	}
	public void setEmpDepartment(String empDepartment) {
		this.empDepartment = empDepartment;
	}
	public double getEmpPerformance() {
		return empPerformance;
	}
	public void setEmpPerformance(double empPerformance) {
		this.empPerformance = empPerformance;
	}
	
	@Override
	public String toString() {
		return "Employee [empid=" + empid + ", empName=" + empName + ", empDepartment=" + empDepartment
				+ ", empPerformance=" + empPerformance + "]";
	}
	@Override
	public int compareTo(Employee o) 
	{
		// TODO Auto-generated method stub		
		if(o.getEmpPerformance()!= this.getEmpPerformance())
		{
			return  (int) (o.empPerformance-this.empPerformance);
		}
		else
		{
			return this.empid - o.empid;
		}
	}	
}

class PerformanceManager
{
	public TreeMap<Employee, Double> emp =  new TreeMap<Employee, Double>();
	public void addEmployee(Employee empl, double bonus)
	{
		emp.put(empl, bonus);
	}
	public void displayeEmp()
	{
		for (Employee map : emp.keySet())
		{
			System.out.println(map);			
		}
	}
	public void highestPerformanceScore()
	{
		System.out.println("Highest performance score "+emp.firstKey());
	}
	public void lowestPerformanceScore()
	{
		System.out.println("Lowest performance score"+emp.lastKey());
	}
	public void avgPerformance()
	{
		double avg = 0;
		for (Employee map : emp.keySet())
		{
			avg+=map.getEmpPerformance();			
		}
		System.out.println("avg Performance Score "+ (avg/emp.size()));
	}	
	public void secondhighestPerformanceScore()
	{
		System.out.println("Second Highest performance score "+emp.higherKey(emp.firstKey()));
	}
	public void highestAnnualBonus()
	{
		Employee HighestBonusemp = null;
		double highestBonus = 0;
		for(Map.Entry<Employee, Double> entry : emp.entrySet())
		{
			if(entry.getValue() > highestBonus)
			{
				HighestBonusemp = entry.getKey();
				highestBonus = entry.getValue();
				
			}	
		}
		System.err.println("hight bonus employee :"+HighestBonusemp);
	}
	
}


























