/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		// Your code goes below here
		System.out.println("What is your base number?");
		int a = sc.nextInt();
		System.out.println("What is your exponent number?");
		int b = sc.nextInt();
		int answer = (pow(a,b));
		System.out.println(("Your answer is : ") + answer);
	
		
	}
	public static int pow(int a, int b){
			//int answer = 0;
			//int d = 0;
		int c = 0;
		while(c!=b){
	    a = (a*a);
		c=c++;
		}
		return a;
	}
	
}
