 package Day__4;

// class Human{
//	 private int Age=12;
//	 private String Name="Spark";
//	 
//	 public int getAge() {
//		 return Age;
//	 }
//	 
//	 public String getName() {
//		 return Name;
//	 }
// }
//public class Encapsulation {
//	public static void main(String[] args) {
//		Human obj=new Human();
//		
//		System.out.println(obj.getName());
//		System.out.println(obj.getAge());
//	}
//}
 

class Human{
	 private int age;
	 private String name;
	 
	 public int getAge() {
		 return age;
	 }
	 
	 public void setAge(int a) {
		 age=a;
	 }
	 
	 public String getName() {
		 return name;
	 }
	 public void setName(String n) {
		 name=n;
	 }
	 
}
public class Encapsulation {
	public static void main(String[] args) {
		Human obj=new Human();
		obj.setAge(3);
		obj.setName("Riya");
		
		System.out.println(obj.getName());
		System.out.println(obj.getAge());
	}	
}
