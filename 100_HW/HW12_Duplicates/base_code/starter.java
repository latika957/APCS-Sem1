/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/

import java.util.*;

class starter {
	public static void main(String args[]) {
	System.out.println("These are the 20 numbers : ");
	int [] arr = new int [20];
	for(int round =0; round <(arr.length - 1); round++){
		arr[round] = (int)(Math.random()*10+1);
		System.out.print(arr[round]+(", "));
	}
	int num = 0;
	int target = (int)(Math.random()*10+1);
	System.out.println("\nHow many numbers are equal to the random target : ");
	for(int round = 0; round <=19; round++){
		if(arr[round]==target){
			num = num +1;
		}
	}
	System.out.println(num);
	int prior = arr[0];
			System.out.println("The numbers that are consecutive and have a consecutive value : ");

	for(int round = 1; round<=19;round++){
		if(arr[round]==(prior+1)){
			System.out.println(("index : ") + round + (" and ") + (round+1));
			System.out.println(("Values : ") + prior + (" and ") + arr[round]);
			prior = arr[round];
			
		}
		prior = arr[round];
	}
	prior = arr[0];
			System.out.println("The numbers that are consecutive and the same : ");

	for(int round = 1; round<=19; round++){
		if(prior==arr[round]){
			System.out.println(("Index : ") + round + (" and ") + (round+1));
			System.out.println(("Values : ") + prior);
		}
		prior = arr[round];
	}
	
	}
}
