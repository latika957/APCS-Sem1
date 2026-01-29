/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number here:");
		double number = sc.nextDouble();
		
		System.out.println(("Here are the next 5 numbers : \n") + (number + 1) + (", ") + (number + 2)+ (", ") + (number +3) + (", ") + (number+4) + (", ") + (number+5));
		System.out.println(("Here are the next 5 multipes of ") + (number) + (" : \n") + (number) + (", ") + (number *2) + (", ") + (number *3) + (", ") + (number *4) + (", ") + (number*5));
		System.out.println("Here is " + number + (" divided by 100 : \n") + (number/100));
		System.out.println("Here is the " + number + (" divided by 10 : \n") + (number/10));
	}
}
