package stackProgram;

import java.util.Stack;

public class ArithmaticProblem 
{
	public static void main(String[] args) 
	{
		String s = "512+4+3-";
		String [] a = s.split(" ");
		Stack<Integer> stack = new Stack<Integer>();
		for ( int i = 0 ; i < s.length() ; i++)
		{
			String temp =a[i];

			try
			{
				stack.push(Integer.parseInt(a[i]));
			}
			catch (NumberFormatException e)
			{
				if (!stack.isEmpty())
				{
					int x = stack.pop();
					int y = stack.pop();
					switch (temp ) 
					{
					case "+" ->stack.push(y+x);
					case "*" ->stack.push(y*x);
					case "-" ->stack.push(y-x);
					case "/" ->stack.push(y/x);
					
					}
					
				}
				
			}
			System.out.println(stack.pop());
		}

		
	}

}
