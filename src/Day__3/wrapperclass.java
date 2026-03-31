package Day__3;

public class wrapperclass {
	public static void main(String[] args) {
		int i=30;
		Integer i2= Integer.valueOf(i);//Wrapping or Boxing
		
		int i3=i2.intValue();// Unboxing
		
		Integer i4=40;//Autoboxing
		int i5=i4;//Autounboxing
		
		System.out.println(i2);
		System.out.println(i2.getClass());
		System.out.println(i3);
		System.out.println(i4);
		System.out.println(i5);
		
		
		String s="12345";
		int in=6758;
		int int1=Integer.parseInt(s);		
		
		System.out.println(int1+in);
		
		
	}

}
