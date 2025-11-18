package entity;

public class account {
	private int number;
	private String holder;
	private double balance;
	
	public account() {
		
	}
	
	public account(int number, String holder, double initialDeposit) {
		this.number = number;
		this.holder = holder;
		deposit(initialDeposit);
	}

	public account(int number, String holder) {
		this.number = number;
		this.holder = holder;
	}

	public int getNumber() {
		return number;
	}

	public String getHolder() {
		return holder;
	}

	public void setHolder(String balance) {
		this.holder = balance;
	}

	public double getBalance() {
		return balance;
	}
	
	public void deposit(double amount) {
		balance += amount;
	}

	public void withdraw(double amount) {
		balance -= (amount + 5);
	}
	
	public String toString() {
		return "Account " 
	+ number 
	+ ", Holder: " 
	+ holder 
	+ ", Balance: $ " 
	+ balance;
	}
}
