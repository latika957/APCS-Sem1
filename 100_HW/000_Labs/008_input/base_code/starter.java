/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		//System.out.print("I love to learn coding remotely."); 
	
		Scanner sc = new Scanner(System.in);
		System.out.println("What is your name?");
		String name = sc.nextLine();
		
		System.out.println("How old are you?");
		int age = sc.nextInt();
		
		System.out.println("What month were you born in? (1-12)");
		int month = sc.nextInt();
		
		System.out.println("What day were you born on? (1-31)");
		int day = sc.nextInt();
		
		System.out.println("What year were you born in?");
		int year = sc.nextInt();
		
		System.out.println("How much is one dollar and two quarters?");
		double money = sc.nextInt();
		
		System.out.println("Your name is " + name + "You were born on " + month + "/" + day + "/" + year);
		System.out.println("You are " + age + "years old!!!");
		System.out.println("You have $" + money + "Ïn your wallet.");
		
		
	}
}
