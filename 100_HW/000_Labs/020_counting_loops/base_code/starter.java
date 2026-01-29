/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		// Your code goes below here
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter your name : ");
		String name = sc.nextLine();
		System.out.println("Please enter a integer : ");
		int number = sc.nextInt();
		int number2 = 0;
		while(number2!=number){
			System.out.println(number2+(". ")+name);
			number2 = number2+1;
		}


		
	}
}
