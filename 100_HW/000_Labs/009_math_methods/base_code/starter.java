/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
	    double maxNum = 	Math.max(13-6*11,30%7*(-2));
		System.out.println("Maximum = " + maxNum);
		
		double Sqrt = Math.sqrt(3 * 8 + 31 % 7);
		System.out.println("Square root = " + Sqrt);
		
		double Power = Math.pow(37 / 3, 35 % 21);
		System.out.println("Power = " + Power);
		
		//double r = (14%3);
		double Pow = Math.pow(2, (14%3));
		double sqt = Math.sqrt(2*6);
		double max = Math.max(Pow, sqt);
		System.out.println("Max = " + max);
		
	}
}
