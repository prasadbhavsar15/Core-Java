package streamApi;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class StreamDemo 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		ArrayList<Integer> list = new ArrayList<Integer>(Arrays.asList(10,20,30,40,50));
		Stream<Integer> s= list.stream();
//		s.forEach(n -> System.out.println(n));
		
//		Stream<Integer> s2 =s.filter(n -> n > 20);
//		s2.forEach(System.out::println);
//		s.filter(n -> n > 20).forEach(System.out::println);
		s.filter(new MyPredicate()).forEach(n-> System.out.println(n));
		
		
	}

}

class MyPredicate implements Predicate<Integer>{

	@Override
	public boolean test(Integer t) {
		if(t < 2) {
			return false;
		}
		boolean isPrime = true;
		for(int i = 2; i <= t/2;i++) {
			if(t%i == 0) {
				isPrime = false;
				break;
			}
		}
		return isPrime;
	}
	
}
