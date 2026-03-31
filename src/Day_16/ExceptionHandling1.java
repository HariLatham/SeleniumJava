package Day_16;


class LimitReachedException extends Exception
{
	LimitReachedException(){
		super();
	}
}


public class ExceptionHandling1 {
	
	int balance=100000;
	int limit=50000;
	void withdraw(int widamt) throws LimitReachedException
	{
		if(widamt>limit) 
		{
			throw new LimitReachedException();
			
			//throw new ArithmeticException
		}
		else {
			balance-=widamt;
			System.out.println("Withdrawl success");
		}
	}
  public static void main(String[] args) throws LimitReachedException {
	  ExceptionHandling1 ob=new ExceptionHandling1();
	  ob.withdraw(40000);
 }
}
