/*
 *	Author:  
 *  Date: 
*/

package pkg;
import java.util.*;

public class BankAccount {
	// -------GLOBAL VARIABLES-------
	String owner;
	int nextAccountNumber;
	double value;
	String active;
	public BankAccount(String a){
		owner = a;
		nextAccountNumber = nextAccountNumber + 1;
		active = "active";
		value = 0;
	}
	public BankAccount(String a, int b){
		owner = a;
		value = b;
		nextAccountNumber = nextAccountNumber +1;
		active = "active";
	}

	public void BankAccount(){
			owner = "unknown";
			value = 0;
			nextAccountNumber = nextAccountNumber +1;
			active = "active";
		}
			public void bankInfo(){
			System.out.println(("Name : ") + owner);
			System.out.println(("Account Number : ") + nextAccountNumber);
			System.out.println(("value : ") + value);
			System.out.println(("Active : ") + active);
		}
	}

	// -------CONSTRUCTORS-------
	

	// -------METHODS-------

