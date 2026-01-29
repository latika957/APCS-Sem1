/*
 *	Author:
 *  Date:
 * 	Collaborator(s):
*/
import pkg.*;
import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Employee Dwight = new Employee(1987,"Dwight", "Schrute", 4416.66);
		Dwight.employeeToString();
		Dwight.raiseSalary(10);
		System.out.println(Dwight.getAnnualSalary());
			Employee Jim = new Employee(2474,"Jim","Halpert", 4416.66);
		Jim.employeeToString();
		Jim.raiseSalary(5);
		System.out.println(Jim.getAnnualSalary());
		
			Employee Pam = new Employee(2011,"Pam","Beesly", 2250);
		Pam.employeeToString();
		Pam.raiseSalary(2);
		System.out.println(Pam.getAnnualSalary());
		
			Employee Rome = new Employee(1234, "Rome", "Stone", 1020);
		Rome.employeeToString();
		 Rome.raiseSalary(50);
		System.out.println(Rome.getAnnualSalary());
		
		
	
		
		
	}
}
