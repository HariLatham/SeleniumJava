package Day__4;



class BankAccount {

    private double balance;   // hidden variable

    // deposit method
    public void deposit(double amount) {
        balance = balance + amount;
    }

    // withdraw method
    public void withdraw(double amount) {
        balance = balance - amount;
    }

    // getter method
    public double getBalance() {
        return balance;
    }
}

public class EncapsulationExample {
	
	    public static void main(String[] args) {

	        BankAccount acc = new BankAccount();

	        acc.deposit(1000);
	        acc.withdraw(200);

	        System.out.println("Balance: " + acc.getBalance());
	    }
	

}
