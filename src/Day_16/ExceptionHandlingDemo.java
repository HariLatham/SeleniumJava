
package Day_16;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ExceptionHandlingDemo {
    public static void main(String[] args) {
    	try {
    	Scanner sc=new Scanner(System.in);
    	int b=sc.nextInt();
    	int a=10/b;
    	System.out.println(a);
    	int ar[]= {1,2};
    	System.out.println(ar[31]);
    	}
    	catch(ArithmeticException e){
    		System.out.println(e);
    		System.out.println("Give valid number greater than 0 ");
    		
    	}
    	catch(InputMismatchException e){
    		System.out.println("Give valid input and input should be numeric");
    	}
    	catch(Exception e) {
    		System.out.println("Exception Handled");
    	}
    	
    	finally {
    		System.out.println("Im finally block");
    	}
  

        System.out.println("hello");
        System.out.println("Welcome to java");
    }
}


