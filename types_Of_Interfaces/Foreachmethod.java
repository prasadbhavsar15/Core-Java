package types_Of_Interfaces;

import java.util.ArrayList;
import java.util.Arrays;

public class Foreachmethod 
{
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<Integer>(Arrays.asList(12,13,14,15,16,17,18,19,20));
		list.forEach(IO::println);
	}

}
