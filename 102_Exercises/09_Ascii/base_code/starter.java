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
		System.out.println("Please input a word : ");
		String word = sc.nextLine();
		if((word.equals("duck")) || (word.equals("Duck"))){
			System.out.println("    _____ ");
			System.out.println("    | . | ");
			System.out.println("    |   |_");
			System.out.println(" ___|   |");
			System.out.println("_|      |");
			System.out.println(" |______|");
			System.out.println("   | |  ");
		}
		if((word.equals("face")) || (word.equals("Face"))){
			System.out.println("  _______   ");
			System.out.println(" |       | ");
			System.out.println("|  .   .  |");
			System.out.println("|         |");
			System.out.println(" |   __  | ");
			System.out.println(" |_______| ");
		}
		if((word.equals("Ball")||(word.equals("ball")))){
			System.out.println("  ______   ");
			System.out.println(" /       \\");
			System.out.println("|         |");
			System.out.println("|         |");
			System.out.println(" \\_______/ ");

		}
		
	}
}
