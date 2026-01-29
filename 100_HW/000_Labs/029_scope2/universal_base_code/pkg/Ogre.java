/*
 *	Author:  
 *  Date: 
*/

package pkg;
import java.util.Scanner;
import java.util.Random;


public class Ogre {
	private String name;
	boolean ugly;
			//Donkey donkey = new Donkey();


	public Ogre() {
		name = "Shrek";
		 ugly = true;
	}

	private String getName(){
		System.out.print(name);
		return name;
	}

	public boolean isUgly(){
		return ugly;
	}

	public void interact(String a){
		String donkey = a;
		System.out.println(getName() + ", what are you doing in my swamp?!"); //got rid of donkey.
		return;
	}


}
