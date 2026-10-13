package Lec40;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map.Entry;

public class Hashmapintro {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		HashMap<String ,Integer >map = new HashMap<>();
		
		map.put("himanshu",1);
		map.put("Dhruv",1);
		map.put("Dhruv",12);
		map.put("avni",26);
		System.out.println(map);
		
		
		System.out.println(map.get("himanshu"));
		System.out.println(map.containsKey("himanshu"));
		
		map.put("avni", map.get("avni")+1);
		System.out.println(map);
		
		System.out.println(map.entrySet());
		
//		for(Entry<String, Integer> set :map.entrySet()) {
//			
//			System.out.println(set.getValue());
//		}
//		
		
		map.remove("avni");
		System.out.println(map.keySet());
		for(String keys:map.keySet()) {
			System.out.println(map.get(keys));
		}
	}
	
	
	
	

	
	
	class Pair <K,V>{
		K key;
		V value;
	}

}
