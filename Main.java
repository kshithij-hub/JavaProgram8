package bankoperation;

public class Main {
	public static void main (String [] args) {
		Bank bank=new Bank();
		
		bank.createAccount(113, 5022000);
        bank.createAccount(91, 2012300);

        
        bank.deposit(1001, 1000);
        bank.withdraw(1002, 500);
        
        System.out.println("Final balances:");
        bank.checkbalance(113);
        bank.checkbalance(91);
	}
	

}
