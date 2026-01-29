/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		// Your code goes below here
	System.out.println("Write a sentece : ");
	String a  = sc.nextLine();
	System.out.println("Write a sentence : ");
	String b = sc.nextLine();
	System.out.println("This is using the methods!");
	one(a);
	two(b);
	}
	public static String one(String a){
		System.out.println(a);
		return a;
	}
	public static String two(String b){
		System.out.println(b);
		return b;
	}
}
