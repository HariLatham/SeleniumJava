package Day_12;
import java.util.Hashtable;

public class Map_HashTableDemo {
	
	public static void main(String[] args) {
		  Hashtable<Integer, String> ht = new Hashtable<>();

	        ht.put(1, "Apple");
	        ht.put(2, "Banana");
	        ht.put(3, "Mango");

	        System.out.println("Hashtable: " + ht);

	        // get()
	        System.out.println("Get key 2: " + ht.get(2));

	        // containsKey()
	        System.out.println("Contains key 3? " + ht.containsKey(3));

	        // remove()
	        ht.remove(1);
	        System.out.println("After remove 1: " + ht);

	        // size()
	        System.out.println("Size: " + ht.size());
	}
}
