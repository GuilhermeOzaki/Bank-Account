package course;

import java.util.Scanner;

import entity.account;

public class Program {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		account ac;
		
		System.out.print("Enter account number: ");
		int ac_number = sc.nextInt();
		sc.nextLine();
		
		System.out.print("Enter account holder name: ");
		String ac_holder = sc.nextLine();
		
		System.out.print("Is there an initial deposit (y/n)? ");
		char response = sc.next().charAt(0);
		
	
		
		if(response == 'y') {
			System.out.print("Enter initial deposit value: ");
			double initialDeposit = sc.nextDouble();
			ac = new account(ac_number, ac_holder, initialDeposit);
		}
		else {
			ac = new account(ac_number, ac_holder);
		}
		System.out.println();
		System.out.println("Account data:");
		System.out.println(ac);
		
		System.out.println();
		System.out.print("Enter a deposit value: ");
		double depositValue = sc.nextDouble();
		ac.deposit(depositValue);
		
		System.out.println("Updated account data: ");
		System.out.println(ac);
		
		System.out.println();
		System.out.print("Enter a withdraw value: ");
		double withdrawValue = sc.nextDouble();
		ac.withdraw(withdrawValue);
		
		System.out.println("Updated account data: ");
		System.out.println(ac);
		
		sc.close();

	}

}
