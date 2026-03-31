package Day_12;

import java.util.LinkedList;
import java.util.List;

public class List_LinkedListDemo {

	public static void main(String[] args) 
	{
		List<String>  fruits = new LinkedList<String>();
		
		fruits.add("Mango");
		fruits.add("Apple");
		fruits.add(null);
		fruits.add(null);
		fruits.add("Guva");
		System.out.println(fruits);
		fruits.addFirst("Banana");
		fruits.addLast("Orange");
		System.out.println(fruits.getFirst());
		System.out.println(fruits.getLast());
		System.out.println(fruits);
		System.out.println(fruits.removeFirst());
		fruits.add(0, "Apple");
		System.out.println(fruits);
		System.out.println(fruits.removeLast());
			    
			    
			    
	

	}

}
