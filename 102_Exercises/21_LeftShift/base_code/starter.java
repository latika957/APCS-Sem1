/*
 *	Author:
 *  Date:
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		String[] tvChars = {
			"Walter White", "Jesse Pinkman", "Saul Goodman", "Rick Grimes",
			"Eleven", "Michael Scott", "Dwight Schrute", "Jim Halpert",
			"Leslie Knope", "Ron Swanson", "Ted Lasso", "BoJack Horseman",
			"Homer Simpson", "Bart Simpson", "Peter Griffin", "Stewie Griffin",
			"Sheldon Cooper", "Geralt (Netflix)", "Wednesday Addams", "Joe Goldberg"
		};

		System.out.println("---------------------------------------------");
		printArray(tvChars);
		System.out.println("---------------------------------------------");
		leftShift(tvChars);
		printArray(tvChars);
		System.out.println("---------------------------------------------");

		
		printArray(tvChars);
		System.out.println("---------------------------------------------");
		leftShift(tvChars, 5);
		printArray(tvChars);
		System.out.println("---------------------------------------------");
		
	}

	public static void printArray(String[] tvChars){
	for(int round = 0; round <= tvChars.length - 1; round++){
		System.out.println(tvChars[round]);
	}
	}

	public static void leftShift(String [] tvChars){
		String Walter = tvChars[0];
	for(int round = 0; round < tvChars.length - 1; round++){
		// if(round == 0){
		// 	tvChars[0] = tvChars[tvChars.length-1];
		// 	//round++;
		// }
		tvChars[round] = tvChars[round+1];
	}
	tvChars[tvChars.length-1] = Walter;	
	}

	public static void leftShift(String [] tvChars, int num){
	leftShift(tvChars);
	}
}
