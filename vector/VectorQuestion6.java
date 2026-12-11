//package vector;
//
//import java.util.Vector;
//
//public class VectorQuestion6 
//{
//	public static void main(String[] args) 
//	{
//		
//	}
//
//}
//class ParkingSlot
//{
//	public int slotNumber;
//	public String vehicleNumber = "";
//	public boolean occupied = false;
//	public ParkingSlot(int slotNumber) 
//	{
//		super();
//		this.slotNumber = slotNumber;
//	}
//	public boolean parkVehicle(String vehicleNumber)
//	{
//		if(occupied == false){
//			this.vehicleNumber = vehicleNumber;
//			occupied = true ;
//			return true;
//		}else{
//			return false;
//		}
//	}
//	public void removeVehicle()
//	{
//		if(occupied == true)
//		{
//			vehicleNumber ="";
//			occupied = false;
//		}
//	}
//	public void displaydetails()
//	{
//		System.out.println("Slot Number : "+slotNumber);
//		System.out.println("occupied Status : "+occupied);
//		if(occupied == true)System.out.println("Vehicle Number :"+vehicleNumber);
//	}	
//}
//
//class ParkingLot
//{
//	Vector <ParkingSlot> slots;
//	
//	public ParkingLot()
//	{
//		for (int i =1 ; i<=5 ;i++)
//		{
//			slots.add(new ParkingSlot(i));
//		}
//	}
//	public void parkVehice(int slotnumber , String vehiclenumber)
//	{
//		boolean isslotFound = true ;
//		for (ParkingSlot slot:slots)
//		{
//			if (slot.slotNumber==slotnumber)
//			{
//				if(slot.parkVehicle(vehiclenumber))
//				{
//					System.out.println("Vehicle Parked Sucesfully..");
//				}
//			}
//			else
//			{
//				System.out.println("Slot Not Available..");
//			}
//			
//		}
//		if(isslotFound == false)
//		{
//			System.out.println("Invalid");
//		}
//	}
//	puS
//}