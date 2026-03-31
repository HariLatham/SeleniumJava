package Day_12;

import java.util.HashMap;
import java.util.Map.Entry;

public class Map_HashMapDemo {
	public static void main(String[] args) {
		
		HashMap <Integer,String> m=new HashMap<>();
		m.put(2, "A");
		m.put(4, "Hari");
		m.put(null, "rio");
		m.put(9, "c");
		
		//Replace with new value
		System.out.println(m);
		m.put(2, "D");
		System.out.println(m);
		
		//check whether it is absent or not,if it absent then add
		m.putIfAbsent(6, "5");
		System.out.println(m);
		
		//check whether it is absent or not,if it absent then add
		m.putIfAbsent(4, "Don");
		System.out.println(m);
		
		//used to get the key and values
		System.out.println(m.containsKey(4));
		System.out.println(m.containsValue("A"));
		
		//
		System.out.println(m.get(2)); // D
		m.remove(9);
		System.out.println(m);
		
		System.out.println(m.entrySet());
		
		
		System.out.println(m.values());
		System.out.println(m.keySet());
		  
		for(Entry<Integer, String> e:m.entrySet()) {
			System.out.println(e);
//			System.out.println(e.getKey());
//			System.out.println(e.getValue());
		}
	}

}
