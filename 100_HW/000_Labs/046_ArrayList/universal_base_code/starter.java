/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;
import java.util.ArrayList;
class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		// Your code goes below here
		BaseClass test = new BaseClass();
		int high = 0;
	ArrayList <String> arr = new ArrayList<String>();
	System.out.println("Welcome to the Cookie Store! \nWhat would you like your #1 cookie to be?");
	String cookie = sc.nextLine();
	arr.add(0, cookie);
	for(int i = 1; i<= Integer.MAX_VALUE; i++){
		System.out.println("Would you like another? (yes/no)");
		String play = sc.nextLine();
		if(play.equals("no")){
			break;
		}
		System.out.println("What would you like your #" + (i+1) + " cookie to be?");
		cookie = sc.nextLine();
		arr.add(i, cookie);
		high = i;
	}
	System.out.println("--------------- \n - Heres your ending cookie batch! - ");
	
	for(int i = 0; i<=high; i++){
		System.out.println("Cookie #" +(i+1) + " : " + arr.get(i));
	}

	}
}
