/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		// Your code goes below here
		Scanner sc = new Scanner(System.in);
		int a = (int)(Math.random()*1000+1);
		int b = 0;
		int c = 0;
		while(true){
			if(c==1)
			System.out.println("Please enter a number between 1-1000 : ");
			b = sc.nextInt();
			c=c+1;
			if(b<a){
				System.out.println("Your number was too low, guess again : ");
				b = sc.nextInt();
			}
			if(a<b){
				System.out.println("Your number was too high, guess again : ");
				b = sc.nextInt();
			}
			if(a==b){
				System.out.println("You got the number!! Congrats!");
				break;
			}
		}



		
	}
}
