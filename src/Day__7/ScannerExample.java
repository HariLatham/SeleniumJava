package Day__7;

import java.util.Scanner;

public class ScannerExample 
{

	public static void main(String[] args) 
	{
		Scanner sca = new Scanner(System.in);
		 String name;
		 int age;
		 float shoeSize;
		 
		 System.out.println("Please enter your name:" );
		 name=sca.nextLine();
		 
		 System.out.println("Please enter your age:" );
		 age=sca.nextByte();
		 
		 System.out.println("Please enter your shoe Size :" );
		 shoeSize=sca.nextFloat();
		 
		 System.out.println("Your name is: "+ name);
		 System.out.println("Your age is: "+age);
		 System.out.println("Your shoe size is: "+shoeSize);
		 

	}

}
