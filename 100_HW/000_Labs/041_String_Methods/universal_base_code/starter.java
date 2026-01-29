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
		System.out.println("Enter a first and last name with a space in the middle : ");
		String name = sc.nextLine();
		int a = name.indexOf(" ");
		
		// for(int i = 0; i< name.length; i++){
		// 	if(name[i].equals(" "));
			System.out.println("The last name is : "+  name.substring(a));
		// }

		
	}
}
