/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		int i;
		String name;
		//Donkey donkey = new Donkey();
		Ogre shrek = new Ogre();
		if(shrek.isUgly()){
			System.out.println((getName("shrek") + " IS UGLY!"));
		}
		//System.out.println(statement);
		System.out.println(interact("shrek"));
		for(i = 0; i < 5; i++){
			System.out.println(interact("donkey"));
		}
		System.out.println("That printed out " + i + " times");

	}
	public static String getName(String a){
	    name = a;
		System.out.print(name);
		return name;
	}
		public void interact(String a){
		String donkey = a;
		System.out.println(getName(donkey) + ", what are you doing in my swamp?!"); //got rid of donkey.
		return;
	}

}
