package hashSet;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;
import java.util.Vector;

// Online examination Registration management system 
public class HashSet_Demo 
{
	public static void main(String[] args) 
	{
		RegistrationManager rm = new RegistrationManager();
		Scanner sc = new Scanner(System.in);
		acceptRegistrationDetails(rm, sc);
		displayRegistrationReport(rm);
		System.out.println("ENter Search Id :");
		int searchid = sc.nextInt();
		if(rm.searchregistration(searchid))
		{
			System.out.println("Record Found :"+searchid+" Sucessfully...");
		
		}
		else
		{
			System.out.println("Record  Not Found :"+searchid+" Try again...");
		}
				
	}
	public static void acceptRegistrationDetails(RegistrationManager rm , Scanner sc)
	{
		System.out.println("Enter number of Registrations : ");
		int n = sc.nextInt();
		System.out.println("ENter Registration Id's : ");
		for (int i = 1 ; i< n ;i++)
		{
			rm.addRegistration(sc.nextInt());
		}
	}
	public static void displayRegistrationReport(RegistrationManager rm)
	{
		System.out.println("Total registrattion attemps : "+rm.registrationAttemps.size());
		System.out.println("Total unique Registrations : "+rm.uniqueResitrations.size());
		System.out.println("Duplicate Registration Attemps"+rm.countduplicateattemps());
		System.out.println("unique Registrations : ");
		rm.displayUniqueRegistrations();
		System.out.println("Maximum Registration Frequency : "+rm.getmaximumFrequency());
		
		System.out.println("Most Frequently Reistration Id : ");
		rm.displaymostFrequntRegistation();
		
		
		
	}
}

class RegistrationManager
{
	public Vector<Integer> registrationAttemps = new Vector<Integer>();
	public HashSet<Integer> uniqueResitrations = new HashSet<Integer>();
	
	public void addRegistration(int registrationId)
	{
		registrationAttemps.add(registrationId);
		uniqueResitrations.add(registrationId);	
	}
	public int countduplicateattemps()
	{
		return (registrationAttemps.size() - uniqueResitrations.size());
	}
	public int getuniqueRegistrationcount()
	{
		return uniqueResitrations.size();
	}
	public void displayUniqueRegistrations()
	{
		for (Integer id : uniqueResitrations)
		{
			System.out.println(id);
		}
	}
	public int getmaximumFrequency()
	{
		int maxCount =0;
		int maxFrequency = 0;
		for(int i =0 ; i < registrationAttemps.size();i++)
		{
			int count =0;
			for (int j =0 ; j<registrationAttemps.size()-1;j++)
			{
				if(registrationAttemps.get(i)== registrationAttemps.get(j));
				{
					count++;
				}	
			}
			if(count>maxCount)
			{
				maxCount=count;
			}
		}
		return maxCount;	
	}
	public void displaymostFrequntRegistation()
	{
		HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
		for(int i=0 ;i<=registrationAttemps.size()-1;i++)
		{
			map.put(registrationAttemps.get(i), (map.getOrDefault(registrationAttemps.get(i), 0)+1));
		}
		int maxFreuency = getmaximumFrequency();
		for(Map.Entry<Integer,Integer> entry : map.entrySet())
		{
			if(entry.getValue()==maxFreuency)
			{
				System.out.println(entry);
			}
			
		}
	}
	
	public boolean  searchregistration(int id)
	{
		return uniqueResitrations.contains(id);
	}
}


































