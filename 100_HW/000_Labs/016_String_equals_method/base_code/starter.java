/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		//System.out.print("I love to learn coding remotely."); 
		System.out.println("Would you like to be a wizard, warrior, or rogue?");
		String role = sc.nextLine();
		if((role.equals("wizard")||(role.equals("Wizard")))){
			System.out.println("You've chosen the Wizard!");
		}
		
		if((role.equals("warrior")||(role.equals("Warrior")))){
		System.out.println("You've chosen the Warrior!");
		}
		if((role.equals("rogue") || (role.equals("Rogue")))){
			System.out.println("You've chosen Rogue!");
		}
		else{
			System.out.println("You've chosen no role. rerun program.");
		}
	}
}
