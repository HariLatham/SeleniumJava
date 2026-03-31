package Day_12;

import java.util.Stack;
import java.util.Vector;

public class List_VectorDemo {
	public static void main(String[] args) {
		Vector<Object> v=new Vector<>();
		v.addElement(null);
		v.add("Hari");
		v.add('H');
		v.add(10);
		v.add(20);
		v.add(30);
		v.add(40);
		v.add(60);
		v.add(50);
		v.add(70);
		v.add(80);
		System.out.println(v);
		System.out.println(v.elementAt(0));
		v.removeElementAt(0);
		System.out.println(v.capacity());//The default size is 10,if it is more than 10 
		//then the value will be update to 20
		
	// STACK
		Stack <Integer> s=new Stack<> ();
		s.push(100);
		s.push(200);
		s.push(300);
		s.push(400);
		System.out.println(s);
		s.pop();
		System.out.println(s);
		System.out.println(s.peek());
		System.out.println(s.search(100));
		System.out.println(s.capacity());
		
		
	}

}
