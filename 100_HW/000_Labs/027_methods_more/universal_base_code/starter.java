/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;
	
class starter {
	public static void main(String args[]) {
			Scanner sc = new Scanner(System.in);

		// Your code goes below here
		//BankAccount x = new BankAccount();
		System.out.println("What is your name?");
		String owner = sc.nextLine();
		System.out.println("What is your balance?");
		double value = sc.nextDouble();
		String active = "active";
		int nextAccountNumber = nextAccountNumber +1;
		
	}
	public static void checkBalance(){
		System.out.println(("Your balace is : ") + value);
	}
	public static void displayAccountInfo(){
		System.out.println(("Name : ") + owner);
		System.out.println(("Account Number : ") + nextAccountNumber);
		System.out.println(("Account Balance : ") + value);
		System.out.println(("Active :  ") + active);
		
	}
}
