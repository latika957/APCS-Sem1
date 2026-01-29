/*
 *	Author:
 *  Date:
 * 	Collaborator:
*/

import java.util.Scanner;
import java.util.Random;
class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		//System.out.print("I love to learn coding remotely.");
		
		int game =  (int)(Math.random()*4);


		if(game==1){
			System.out.println("The goal of the game is to guess the word with two hints. \n \n Its a planet! \n What is your guess?");
			String x = sc.nextLine();
		if((x.equals("Earth")) || (x.equals("earth"))){
			System.out.println("You got it! Woo!");
		}else if((!(x.equals("Earth"))) || (!(x.equals("earth")))){	
			System.out.println("You sadly did not guess right, heres another hint! \n  It is the only planet with humans on it! \n What is your guess?");
			String y = sc.nextLine();
		if((y.equals("Earth"))||(y.equals("earth"))){
			System.out.println("You got it! Woo!");
		}
		else if((!(y.equals("Earth"))) || (!(y.equals("earth")))){
			System.out.println("The answer was Earth.");
		}
		}
		
		}
		

			if(game==2){
	
			System.out.println("The goal of the game is to guess the word with two hints. \n \n Its a planet! \n What is your guess?");
			String d = sc.nextLine();
		if((d.equals("Mars"))||(d.equals("mars"))){
			System.out.println("You got it! Woo!");
		}
		else if(!(d.equals("Mars"))||((!(d.equals("mars"))))){	
			System.out.println("You sadly did not guess right, heres another hint! \n  It is a planet that is red! \n What is your guess?");
			String f = sc.nextLine();
		if((f.equals("Mars"))||(f.equals("mars"))){
			System.out.println("You got it! Woo!");
		}
		else if((!(f.equals("Mars")))||(!(f.equals("mars")))){
			System.out.println("The answer was Mars.");
		}
		
		}
		}
		
		
		
			if(game==3){
			System.out.println("The goal of the game is to guess the word with two hints. \n \n Its a planet! \n What is your guess?");
			String h = sc.nextLine();
		if((h.equals("Pluto"))||(h.equals("pluto"))){
			System.out.println("You got it! Woo!");
		}
		else if((!(h.equals("Pluto")))||(!(h.equals("pluto")))){	
			System.out.println("You sadly did not guess right, heres another hint! \n  It is a dwarf planet! \n What is your guess?");
			String i = sc.nextLine();
		if((i.equals("Pluto")) ||(i.equals("pluto"))){
			System.out.println("You got it! Woo!");
		}
		else if((!(i.equals("Pluto")))||(!(i.equals("pluto")))){
			System.out.println("The answer was Pluto.");
		
		}
		}
		}
	
		
	}
}
