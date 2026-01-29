/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		//System.out.print("I love to learn coding remotely."); 
		Scanner sc = new Scanner(System.in);
		double total = 100;
		System.out.println("Slot Machine Rules: ");
		System.out.println("1. Each player starts with $100.");
		System.out.println("2. Input a wager less than your total amount of money.");
		System.out.println("3. The slot machine will roll 3 numbers from 1 to 10.");
		System.out.println("a. If two numbers match, you double your money.");
		System.out.println("b. If three numbers match, you triple your money.");
		System.out.println("c. If none match, you lose your money.");
		System.out.println("--------------------------------------------------");
		String  play = ("blank");
		//double wage = 0.0;
		while(true){
			System.out.println("Would you like to play the slots? (Yes/yes/Y/y) :");
			 play = sc.nextLine();
			if((play.equals("Yes"))||(play.equals("yes"))||(play.equals("Y"))||(play.equals("y"))){
			
			System.out.println(("You have $")+total +(". How much would you like to wager? "));
			double wage = sc.nextDouble();
			sc.nextLine();
			if(wage>total){
				System.out.println(("You only have $")+ total+(". Please enter a smaller number : "));
				wage = sc.nextDouble();
			}
			if(wage<0.0){
				System.out.println("Sneaky no negatives or zero!");
					System.out.println(("You only have $")+ total+(". Please enter a larger number : "));
				wage = sc.nextDouble();
			}
			int random1 = ((int)(Math.random()*10+1));
			int random2 = ((int)(Math.random()*10+1));
			int random3 = ((int)(Math.random()*10+1));
			System.out.println("Great Lets Play!\n Your rolls are : ");
			System.out.println("_____________");
			System.out.println(("| ") + random1 + (" | ") + random2 + (" | ") + random3 + (" |"));
			System.out.println("_____________");
			if((random1==random2)&&(random2==random3)&&(random1==random3)){
				total = total+(wage*3);
				System.out.println(("You Won! Your wager has now been tripled!\n You now have $")+total);
			}
			if((random1!=random2)&&(random1!=random3)&&(random3 != random2)){
				total = total - wage;
				System.out.println(("Didn'nt win this time, better luck next time! \n You now have $")+total);
			}
			if((random1==random2)&&(random1!=random3)||(random1==random3)&&(random3!=random2)||(random2==random3)&&(random2!=random1)){
				total=total+(wage*2);
				System.out.println(("You won! Your wager has been doubled!\n You now have $") + total);
			}
			if((total==0.0)||(total<0.0)){
				System.out.println("You've run out of money! Thanks for coming! Come back soon!");
				break;
			}
		
			
		}
		if((play.equals("n"))||(play.equals("N"))||(play.equals("No"))||(play.equals("no"))){
			System.out.println(("Sad to see you go! You still have $")+ total+(" left. Come again soon! Thanks!"));
			break;
		}
		}
	}
}
