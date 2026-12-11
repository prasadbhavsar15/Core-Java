package stackProgram;

import java.util.*;
//import java.util.Stack;
//import java.util.Vector;

public class StackReverse 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		Stack<Character> stack = new Stack<Character>();
		for (int i = 0 ; i <= s.length()-1 ; i++)
		{
			
			stack.push(s.charAt(i));
		}
		
		String result ="";
		int size = stack.size();
		for (int i = 0; i<= size-1;i++)
		{
			result+=stack.pop();
		}
		System.out.println(result);
	}
	
}
//class Stack extends Vector
