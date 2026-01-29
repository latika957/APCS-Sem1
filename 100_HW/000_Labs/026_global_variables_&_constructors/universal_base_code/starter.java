/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		// Your code goes below here
		//BankAccount x = new BankAccount();
		BankAccount rome = new BankAccount("rome stone");
		rome.bankInfo();
		System.out.println();
		System.out.println("----------------------------------");
		System.out.println();
		BankAccount Stone = new BankAccount("Stone lone", 1234);
		Stone.bankInfo();
			System.out.println();
		System.out.println("----------------------------------");
		System.out.println();
		BankAccount Niall = new BankAccount();
		Niall.bankInfo();
		System.out.println();
		System.out.println("----------------------------------");
		System.out.println();
		BankAccount Louis = new BankAccount("Louis Tomlinson");
		Louis.bankInfo();
		
		
	}
}
