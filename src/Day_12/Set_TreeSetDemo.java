package Day_12;

import java.util.Set;
import java.util.TreeSet;

public class Set_TreeSetDemo {
	public static void main(String[] args) {
		Set <Object> t=new TreeSet<>();
		t.add(10);
		t.add(20);
		t.add(30);
		t.add(40);
		t.add(50);
		t.add(60);
		t.add(70);
		System.out.println(t);
		t.clear();
		System.out.println(t);
		
	}
}
