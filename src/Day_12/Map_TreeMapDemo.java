package Day_12;

import java.util.Map.Entry;
import java.util.TreeMap;

public class Map_TreeMapDemo {
	public static void main(String[] args) {
	      TreeMap<Integer, String> map = new TreeMap<>();

	        map.put(30, "Mango");
	        map.put(10, "Apple");
	        map.put(20, "Banana");
	        map.put(40, "Orange");
	        System.out.println("TreeMap: " + map);

	        System.out.println("First Key: " + map.firstKey());
	        System.out.println("Last Key: " + map.lastKey());

	        System.out.println("Get key 20: " + map.get(20));

	        map.remove(30);
	        System.out.println("After remove 30: " + map);

	        System.out.println("Keys: " + map.keySet());
	        System.out.println("Values: " + map.values());
	        System.out.println("Entries: " + map.entrySet());
	        
	        for(Entry <Integer,String> e:map.entrySet()){
	        	System.out.println(e);
	        	System.out.println(e.getValue());
	        	System.out.println(e.getKey());
	        	
	        }
	}

}
