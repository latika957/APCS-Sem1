/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		// Your code goes below here
		BaseClass test = new BaseClass();
	//	String response = " ";	
		System.out.println("What symbol would you like?");
		 String symbol = sc.nextLine();
		System.out.println("What height would you like?");
		int height = sc.nextInt();
		System.out.println("What width would you like?");
		int width = sc.nextInt();
		// System.out.println("What character would you like?");
		// String word = sc.nextLine();
		
		//System.out.println(height+symbol+width);
	
		for(int i = 1; i<=height; i++){
			for(int l = 1; l<=width; l++){
				System.out.print(symbol);
			}
			System.out.println();
		}


		
	}
}
