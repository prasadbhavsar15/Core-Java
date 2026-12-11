package string;

public class String_First 
{
	 public static void main(String[] args) 
	 {
		 StringBuilder sb = new StringBuilder("ABCD");
		 System.out.println(sb);
		 System.out.println(sb.append("EF"));//Use of Append
		 System.out.println(sb.insert(2, "xyz"));// index , String 
		 System.out.println(sb.delete(1, 3));// upto index value 1 to 2
		 System.out.println(sb.charAt(2));
		 System.out.println(sb.substring(4));
//		 System.out.println(sb);
		 String s = "Java";
		 System.out.println(s.endsWith("va"));
		 System.out.println(s.strip().charAt(0));
	 }

}
