package Day__4;

class Human1{
	 private int age; // 0
	 private String name; //null
	 public int getAge() {
		 return age;
	 }
	 public void setAge(int age) {
		this.age = age;
	 }
	 public String getName() {
		 return name;
	 }
	 public void setName(String name) {
		 name = name;
	 }		 
}
public class Encapsulation2 {
	public static void main(String[] args) {
		Human1 obj=new Human1();
		obj.setAge(3);
		obj.setName("Riya");
		
		
		System.out.println(obj.getAge());
		System.out.println(obj.getName());
	}
}

