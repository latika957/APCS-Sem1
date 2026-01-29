/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		//System.out.print("I love to learn coding remotely."); 
		Scanner sc = new Scanner(System.in);
		System.out.println("What is your name? ");
		String name = sc.nextLine();
		
		System.out.println("What is your title? Ex : Slayer of demons ");
		String title = sc.nextLine();
		
		System.out.println("Would you like to be witch, wizard, or muggle?");
		String role = sc.nextLine();
	
		
		if((role.equals("witch"))||(role.equals("Witch"))){
			System.out.println("You've chosen the Witch!");
		}
		if((role.equals("Wizard")) || (role.equals("wizard"))){
			System.out.println("You've chosen the Wizard!");
		}
		if((role.equals("muggle") || (role.equals("Muggle")))){
			System.out.println("You've chosen the Muggle!");
		}
		
		System.out.println("You have 20 skill points to spend in the following : Strength, Dexterity, Intelligence and Charisma. Spend them wisely.");
		int total = (20);
		System.out.println("Strength (1-10) : ");
		int Strength = sc.nextInt();
		
		if(Strength<1){
			System.out.println("Please input a larger number. Strength (1-10) : ");
			Strength =  sc.nextInt();
		}
		if(Strength<1){
			System.out.println("Please input a larger number. Strength (1-10) : ");
			Strength =  sc.nextInt();
		}
		
		if(Strength>10){
			System.out.println("Please input a smaller number. Strength (1-10) : ");
			Strength = sc.nextInt();
		}
		if(Strength>10){
			System.out.println("Please input a smaller number. Strength (1-10) : ");
			Strength = sc.nextInt();
		}
		int num1 = (total - Strength);
		
		System.out.println(("You have ") + num1 + (" points left to spend."));
		
	
	
		System.out.println("Dexterity (1-10) : ");
		int dexterity = sc.nextInt();
		
		if(dexterity<1){
			System.out.println("Please input a larger number. Dexterity (1-10) : ");
			dexterity = sc.nextInt();
		}
		if(dexterity<1){
			System.out.println("Please input a larger number. Dexterity (1-10) : ");
			dexterity = sc.nextInt();
		}
		if(dexterity>10){
			System.out.println("Please input a smaller number. Dexterity (1-10) : ");
			dexterity = sc.nextInt();
		}
		if(dexterity>10){
			System.out.println("Please input a smaller number. Dexterity (1-10) : ");
			dexterity = sc.nextInt();
		}
		
		if(num1<dexterity){
			System.out.println(("Please input a number that is less than the amount of points you have left ") + num1 + ("."));
			dexterity = sc.nextInt();
		}
		int num2 = (num1 - dexterity);
		System.out.println(("You have ") + num2 + (" points left to spend."));
		
		
		System.out.println("Intelligence (1-10) : ");
		int Intelligence = sc.nextInt();
		
		if(Intelligence<1){
			System.out.println("Please input a larger number. Intelligence (1-10) : ");
			Intelligence = sc.nextInt();
		}
		if(Intelligence<1){
			System.out.println("Please input a larger number. Intelligence (1-10) : ");
			Intelligence = sc.nextInt();
		}
		
		if(Intelligence>10){
			System.out.println("Please input a smaller number. Intelligence (1-10) : ");
			Intelligence = sc.nextInt();
		}
		if(Intelligence>10){
			System.out.println("Please input a smaller number. Intelligence (1-10) : ");
			Intelligence = sc.nextInt();
		}
		if(num2<Intelligence){
			System.out.println(("Please input a number smaller than the amout of points you have left ") + num2 + ("."));
		}
		int num3 = (num2 - Intelligence);
		
	
		System.out.println(("You have ") + num3 + (" points left"));
		System.out.println("Charisma (1-10) : ");
		int charisma = sc.nextInt();
		
		if(charisma<1){
			System.out.println("Please input a larger number. Intelligence (1-10) : ");
		}
		if(charisma<1){
			System.out.println("Please input a larger number. Intelligence (1-10) : ");
		}
		
			if(charisma>10){
			System.out.println("Please insert a smaller number. Charisma (1-10) : ");
			}
		if(charisma>10){
			System.out.println("Please insert a smaller number. Charisma (1-10) : ");
		}
		if(num2<charisma){
			System.out.println(("Please input a number that is smaller than the amount of points that you have (") + num2 + (")."));
		}
		int num4 = (num3-charisma);
		System.out.println(("You have ") + num4 +(" points left."));
		
	
		System.out.println("--------------------------------------------------");
		System.out.println(("You are ") + name + (" the ") + title + (" OF CVHS."));
		System.out.println(("You are a ") + role + ("With the following stats."));
		System.out.println(("Strength : ") + Strength);
		System.out.println(("Dexterity : ") + dexterity);
		System.out.println(("Intelligence : ") + Intelligence);
		System.out.println(("Charisma : ") + charisma);
		System.out.println(("Good luck on your quest ") + name + ("!"));
		
		

		
	}
}
