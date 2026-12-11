package demo;

public class demo
{
	public static void main(String[] args) 
	{
		int age=32 ;
		age =(byte) age;//variable reinitialization
		System.out.println(age);
		
		System.out.println(4+5); //9
		System.out.println(4-5); //-1
		System.out.println(4*2); //8
		System.out.println((double) 7/5); //1
		System.out.println(7%5); //2
		
		// Concatenation operations
		System.out.println('a'+'b');           //135
		System.out.println("Hello "+"world");  //Hello world
		System.out.println("hello"+10);        //hello10
		System.out.println("hello"+10+10);     //hello1010
		System.out.println("hello"+(10+20));   //hello30
		System.out.println(10+20+"hello");     //30hello
		System.out.println("hello"+'A');       //helloA
		System.out.println("hello"+('a'+13));  //hello110
		
		
		//conditional operator 
		
		
	}

}
