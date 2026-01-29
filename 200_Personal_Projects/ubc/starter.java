/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		// Your code goes below here
		BaseClass test = new BaseClass();
		//boolean resp;
		System.out.println("What is your name?");
		String name = sc.nextLine();
		System.out.println("Would you like to play uno? (Yes/yes/No/no)");
		String response = sc.nextLine();
	
		if((response.equals("No"))||(response.equals("no"))){
			//resp = false;
			System.out.println("See you next time!");
		}
		if(!((response.equals("No"))||(response.equals("no"))||(response.equals("Yes")) || (response.equals("yes")))){
			System.out.println("Not applicable, please rerun.");
		}
	
			if((response.equals("Yes")) || (response.equals("yes"))){
			//resp = true;
				System.out.println("How many players would you like to play with? (up to 10)");
			int players = sc.nextInt();
			BaseClass [] player = new BaseClass [players];
			// player [] name = new player [players];
			// for(int i = 1; i<=players; i++){
			// 	BaseClass [i] = new BaseClass [players];
			// }
			for(int i =0; i<players; i++){
				player[i] = BaseClass.player()
			}
		}
	
		
		
		
		
	}

	
}
