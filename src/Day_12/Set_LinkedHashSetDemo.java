package Day_12;

import java.util.LinkedHashSet;

public class Set_LinkedHashSetDemo {
	
	public static void main(String[] args) {
		LinkedHashSet <Integer> ls=new LinkedHashSet <>();
		ls.add(20);
		ls.add(30);
		ls.add(19);
		ls.add(40);
		ls.add(null);
		ls.add(null);
		System.out.println(ls);
		System.out.println( ls.getLast());
		
		
	}
}