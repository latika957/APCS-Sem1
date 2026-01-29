package pkg;
import java.util.Scanner;
import java.util.Random;


public class Spiderman {
	String actor;		// What's the actors name?
	int age;			// What's the age of the actor?
	String villain;		// Who's the arch nemesis of this Spiderman?
	public Spiderman(String a, int b){
		actor = a;
		age= b;
		villain = "unkown";
		//System.out.println(a + (", ") + b);
		return;
	}
	public Spiderman(String a, int b, String c){
		actor = a;
		age = b;
		villain = c;
		//System.out.println(a + (", ") + b + (", ") + c);
		return;
	}
	public Spiderman(String a){
		actor = a;
		age = 0;
		villain = "Unknown";
	}
	public Spiderman(int b){
		actor = "Unknown";
		age = b;
		villain = "Unknown";
	}
	public void print(){
		System.out.println(("Actor : ") + actor);
		System.out.println(("age : ") + age);
		System.out.println(("Villain : ") + villain);
	}
	//public void spiderman(){
		//actor = "Unknown";
		//age = 0;
		//Villain = "Unknown";
	//}

	// Create constructors for each combination of actor/age/villain. Use the defaults above if not an input parameter.
	// Default constructor! 				Actor - Unknown, Age - 0, Villain - Unknown
	// String Actor constructor! 			Age - 0, Villain Unknown 
	// int Age constructor! 				Actor - Unknown, Villain Unknown
	// String Actor, int Age constructor! 	Villain Unknown
	// String Actor, int Age, String Villain constructor!		
	
	// ---------------------------------------
	// Create accessor and mutator methods for actor, age, and villain (6 total methods)
	// Ex: getAge and setAge
	


	// ---------------------------------------
	public void fight(){
		System.out.println("Spidey shoots his web at " + villain);
	}

	public void printArt(){				// Prints out Spidey!
	System.out.println("           :              ");  
    System.out.println("           ;              ");   
    System.out.println("          :               ");   
    System.out.println("          ;               ");   
    System.out.println("         /                ");   
    System.out.println("       o/                 ");   
    System.out.println("     ._/\\___,             ");    
    System.out.println("         \\                ");   
    System.out.println("         /    			  "); 
	}
}
