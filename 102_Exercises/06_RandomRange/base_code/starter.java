/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		//System.out.print("I love to learn coding remotely."); 
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter two integers to create a range for your random number.");
		System.out.println("Enter your first integer here : ");
		int x = sc.nextInt();
		System.out.println("Enter your second number (bigger than the first integer) : ");
		int y = sc.nextInt();
		
		if (x>y){
			System.out.println("Please enter a number larger than "+x (" : "));
			y = sc.nextInt();
		}
		

		System.out.println(("Your range is ") +x+ (" to ") + y + ("."));
		System.out.println("Here are 5 numbers in that range.");
		System.out.print((int)(Math.random()*(y-x)+x));
		System.out.print(", ");
		System.out.print((int)(Math.random()*(y-x)+x));
		System.out.print(", ");
		System.out.print((int)(Math.random()*(y-x)+x));
		System.out.print(", ");
		System.out.print((int)(Math.random()*(y-x)+x));
		System.out.print(", ");
		System.out.print((int)(Math.random()*(y-x)+x));
		
		
		
		
	}
}
