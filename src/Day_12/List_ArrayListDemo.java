package Day_12;


import java.util.List;
import java.util.ArrayList;

public class List_ArrayListDemo {

	public static void main(String[] args) {
		
		// Declaration
		
	//	ArrayList<Object> mylist=new ArrayList<>();
		List mylist=new ArrayList();
	//	ArrayList <String> mylist=new <String>ArrayList();
		
	//	List<String> mylist = new ArrayList<>();

		
		
		// Adding data into ArrayList
		
		mylist.add("A");
		mylist.add("B");
		mylist.add("Welcome");
		mylist.add("C");
		mylist.add("D");
		mylist.add("E");
		mylist.add("F");
		mylist.add("D");
		
		//Size of arrayList
		System.out.println("Size of an arrayist: "+mylist.size());
		
		
		//printing of arrayList
		System.out.println("Printing of arraylist:"+mylist);
		
		
		//removing element from an arrayList
		mylist.remove(5); //here 5 is the index of element 
		System.out.println("After removing "+mylist ); // [100, 10.5, Welcome, true, A, null, null]
		
		
		//Insert element into Arraylist
		
		mylist.add(2,"Java");
		System.out.println("After inserting:"+mylist);//[100, 10.5, Java, Welcome, true, A, null, null]
		 
		//Modify element in the ArrayList(Modify/replace/change)
		
		mylist.set(2,"python");
		System.out.println("After replacing:"+mylist); //[100, 10.5, python, Welcome, true, A, null, null]
		
		//Access  specific elements from arraylist
		System.out.println(mylist.get(3));  // here index is 3
		
		//Reading all the elements from arraylist
		
		// using normal for loop
		
		/*for(int i=0;i<mylist.size();i++) {
			System.out.println(mylist.get(i));
		}
		*/
		
		// using enhanced for loop
		
		/*for( Object x:mylist) {
			System.out.println(x);
		}
		*/
		
		// using iterator
		
		/*Iterator <Object> it=mylist.iterator();
		 
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		*/
		
		// checking arraylist is empty or not
		
		System.out.println("Is arraylist empty?"+mylist.isEmpty());
		
		
	/*	// remove all the elements from array list
		
		ArrayList<Object> mylist2=new ArrayList<>();
		mylist2.add(100);
		mylist2.add("welcome");
		
		mylist.removeAll(mylist2);
		
		System.out.println("After removing multiple elements:"+mylist);
		
		//remove all the elements/clear
		mylist.clear();
		System.out.println("Is arrayList empty?:"+mylist.isEmpty()); */
		
	}

}
