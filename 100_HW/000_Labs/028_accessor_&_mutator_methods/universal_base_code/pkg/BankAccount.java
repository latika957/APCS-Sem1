/*
 *	Author:  
 *  Date: 
*/

package pkg;
import java.util.*;

public class BankAccount {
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
	public BankAccount(String a, double b){
		owner = a;
		value = b;
		nextAccountNumber = nextAccountNumber +1;
		active = "active";
	}
	public void setOwner(String a){
		owner = a;
		return;
	}
	public String getOwner(){
		return owner;
	}
	public void deposit(double a){
		value = a;
	}
	public void withdraw(double a){
		if(value < a){
			System.out.println("Insufficent funds");
			return;
		}
		if(value>=a){
		value = value - a;
		return;
		}
	}
	public void closeAccount(){
		System.out.println(("Account closed for ") + owner + (". \n Account is closed. Cannot deposit."));
	}
	public Double getBalance(){
	
		return value;
	}
	public void checkBalance(){
		System.out.println(("Current Account Balance : ") + value);
		return;
	}
	public BankAccount(){
			owner = "unknown";
			value = 0;
			nextAccountNumber = nextAccountNumber +1;
			active = "active";
		}
	
			public void displayAccountInfo(){
			System.out.println(("Name : ") + owner);
			System.out.println(("Account Number : ") + nextAccountNumber);
			System.out.println(("value : ") + value);
			System.out.println(("Active : ") + active);
			return;
		}
		//public displayAccountInfo()
		
	// -------GLOBAL VARIABLES-------


	// -------CONSTRUCTORS-------
	

	// -------METHODS-------

}