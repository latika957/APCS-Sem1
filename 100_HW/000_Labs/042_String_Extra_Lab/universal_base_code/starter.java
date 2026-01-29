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
	System.out.println("Enter a sentence.");
	String input = sc.nextLine();		

	String result = "";
	String last = "";
	while(true){	
		int end = input.length();
	int first = input.lastIndexOf(" ");
		if(first==-1){
			last = (input.substring(0));
			break;
		}
		result = result + " "+input.substring(first+1, end);	
		input = input.substring(0, first);

	}
	System.out.print(result+" "+last);
	}
}
