/*
 *	Author:  
 *  Date: 
*/

package pkg;
import java.util.Scanner;
import java.util.Random;


public class Donkey {
	private String name;

	private Donkey() {
		name = "Donkey";
	}

	private String getName(){
		return name;
	}

	public void interact(String a){
		System.out.println(getName() + ", parfaits may be the most delicious thing on the whole planet!");
		return;
	}



}
