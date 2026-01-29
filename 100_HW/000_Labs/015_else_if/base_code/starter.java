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
		
		System.out.println("Choose a random number between 1-1000 : ");
		int x = sc.nextInt();
		int random = (int)(Math.random()*1000+1);
		if(x<random){
			System.out.println(("Your number was smaller than the number. The number was ") + random + ("."));
		
		}
		if(x>random){
			System.out.println(("Your number was larger than the number. The number was ") + random + ("."));
		}
		
		if(x==random){
			System.out.println("Your number was the same " + random);
		}
		
	}
}
