package Day_12;

import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class Map_LinkedHashMapDemo {
	public static void main(String[] args) {
		LinkedHashMap<Integer,String>map=new LinkedHashMap<>();
        map.put(10, "Apple");
        map.put(20, "Banana");
        map.put(30, "Mango");

        System.out.println("Original Map: " + map);

        // get()
        System.out.println("Get key 20: " + map.get(20));

        // containsKey()
        System.out.println("Contains key 30? " + map.containsKey(30));

        // containsValue()
        System.out.println("Contains value Mango? " + map.containsValue("Mango"));

        // remove()
        map.remove(10);
        System.out.println("After removing key 10: " + map);

        // replace()
        map.replace(30, "Orange");
        System.out.println("After replacing key 30: " + map);

        // size()
        System.out.println("Size: " + map.size());

        // keySet(), values(), entrySet()
        System.out.println("Keys: " + map.keySet());
        System.out.println("Values: " + map.values());
        System.out.println("Entries: " + map.entrySet());
		
        for(Entry <Integer,String> e:map.entrySet()) {
        	System.out.println(e);
        	System.out.println(e.getKey());
        	System.out.println(e.getValue());
		
        }
	}

}
