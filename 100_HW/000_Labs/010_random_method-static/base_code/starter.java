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
		int x = (int)(Math.random() * 9);
		System.out.println(("A number between 0-9 : ") + x);
		
		//System.out.println( Math.random() * 9);
		
		Double a = (double)(Math.random()*0.9*10.1);
		System.out.println(("A number between 1-10 : ") + a);
		
		Double b = (double)(Math.random()*2.5*3.5);
		System.out.println(("A number between 2.5-3.5 : ") + b);
		
		Double c = (double)(Math.random()*14*589);
		System.out.println(("A number between 14-589 : ") + c);

		

	}
	
}

