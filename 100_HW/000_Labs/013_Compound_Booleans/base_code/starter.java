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
		System.out.println("Please enter your first number : ");
		double x = sc.nextInt();
		
		System.out.println("Please enter your second numer : ");
		int y = sc.nextInt();
		
		System.out.println("Please enter your third number : ");
		int z = sc.nextInt();
		
		if((x<y) && (x<z)){
			System.out.println("Your first number is the smallest of the three.");
			System.out.println("The number was " + x);
		}
		if((y<x) && (y<z)){
			System.out.println("Your second number is the smallest of the three.");
			System.out.println("The number was " + y);
			
		}
		if((z<x) && (z<y)){
			System.out.println("Your third number is the smallest of the three.");
			System.out.println("The number was " + z);
			
		}
	}
}
