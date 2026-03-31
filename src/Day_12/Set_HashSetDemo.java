package Day_12;

import java.util.HashSet;
import java.util.Iterator;

public class Set_HashSetDemo {

	public static void main(String[] args) {
		HashSet <Object>hs=new HashSet<>();
		hs.add("Hari");
		hs.add(10);
		hs.add(30);
		hs.add(40);
		hs.add(50);
		hs.add(60);
		System.out.println(hs);    
		
		//for each
		
		/*for(Object a:hs) {
			System.out.println(a);
		}
		*/
		
		
		Iterator <Object> o=hs.iterator();
		while(o.hasNext()) {
			System.out.println(o.next());
		}
	}

}
