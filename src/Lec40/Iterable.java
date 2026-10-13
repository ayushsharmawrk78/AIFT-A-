package Lec40;

import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;

public class Iterable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int []arr = new int [5];
System.out.println(arr[0]);
		HashSet<Integer>set = new HashSet<>();
		set.add(1)
		;
		set.add(2);

		
		Iterator<Integer> it = set.iterator();
		
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
		
//		Enumeration<Integer>en = set.e
		 
	}

}
