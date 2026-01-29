/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		// Your code goes below here
		//BaseClass test = new BaseClass();
		String name;
		int age;
		System.out.println("Dog name?");
		 name = sc.nextLine();
		System.out.println("What age should dog be?");
		 age = sc.nextInt();
		System.out.println(getName(name) + (" is a Dog. \nThat is ") + getAge(age) + (" years old!"));
		System.out.println("Toto is a Cairn Terrier that is 1 years old!");
		System.out.println(getName(name) + (" is sleeping! Don't wake ") + getName(name)+ (" up! \nToto is sleeping too!"));


	}
public static String getName(String a){
		//String Name = this.name;
		//System.out.println(name);
		String Name = a;
		
		return Name;
	}
	public static int getAge(int a){
		//ystem.out.println(age);
		//int Age = this.age;
		int Age = a;
		return Age;
	}
}
