package demo;

public class CheckChar 
{
	public static void main(String[] args) 
	{
		System.out.println("checking the charecter is uppercase or lowercase");
		char a='D';
		String result=(a>64 &&a<97)?"uppercase letter":"lowercase letter";
		System.out.println("the given letter is : "+result);
		
	}

}
