package bankoperation;
import java.util.HashMap;

;

public class Bank {
	private  HashMap<Integer, Double> accounts = new HashMap<>();
	
	public void createAccount(int accno,double balance) {
		accounts.put(accno,  balance);
		System.out.println(" Creating account " +accno + "with " + balance);
	}
	
	public void deposit( int accno,double amt) {
		if(accounts.containsKey(accno)) {
			double newbalance=accounts.get(accno)+amt;
			accounts.put(accno, newbalance);
		}else
		{
			System.out.println("Account "+ accno + "not found" );
		}
	}
	public void withdraw(int accno, double amt ) {
		if(accounts.containsKey(accno)) {
			double balance=accounts.get(accno);
			if(balance>=amt) {
				double newbalance=balance-amt;
				accounts.put(accno,newbalance);
				System.out.println(" Withdraw "+ amt +" from account " + accno + "->balance="+newbalance);
				}
			else {
				System.out.println("Account " + accno + " not found!");
			}
			
		}
	}
	public void checkbalance(int accno) {
		if(accounts.containsKey(accno)) {
			System.out.println("Account " + accno +":" +accounts.get(accno));
		}
		else {
			System.out.println("Account"+ accno + "not found ");
			
			
		}
	}

}
