package Day_13;

public class Student {
	
	//constructor
	
//	Student(){
//		System.out.println("Constructor is called");
//	}
//	public static void main(String[] args) {
//		Student cd = new Student();
//		
//	}
	
	//Parameterized Constructor
	
	/*int id;
	String name;	
	Student(){
		System.out.println("Empty Constructor");
	}	
	Student(int i,String n){
		System.out.println(i);
		System.out.println(n);		
	}	
	public static void main(String[] args) {
		Student s1=new Student(101,"Hari");
		Student s2=new Student(102,"Honey");		
	}*/
	
	String myname;
	Student(){
		
	}
	void setname(String myname){
		this.myname=myname;
		
	}
	public static void main(String[] args) {
		Student s=new Student();
		s.setname("Hari");
		System.out.println(s.myname);	
	}
}