package LEC39;

import java.util.HashMap;
import java.util.HashSet;
import java.util.TreeSet;

public class Set {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		HashSet<Double>set = new HashSet<>();
//		
//		for (int i = 0; i <100; i++) {
//			set.add(Math.random()*i);
//		}
//
//		System.out.println(set);
//	System.out.println(set);
//		
//		
//		
//	
//		System.out.println(set.contains(1));
//		set.remove(1);
//		System.out.println(set);
//		
//		set.add(null);
//		System.out.println(set);
		
		TreeSet<Integer>ts = new TreeSet<>();
		
	ts.add(-1);
	System.out.println(ts);
	ts.add(-9);

	System.out.println(ts);
	ts.add(10);
	ts.add(20);
	ts.add(-91);
	System.out.println(ts);
	}

}
