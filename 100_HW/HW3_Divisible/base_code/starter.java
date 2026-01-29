/*
 *	Author:
 *  Date:
 * 	Collaborator: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		//System.out.print("I love to learn coding remotely.");
	
		Scanner sc = new Scanner(System.in);
		System.out.println("Please put your first number here : ");
		int x = sc.nextInt();
		
		System.out.println("Please put your second number here : ");
		int y = sc.nextInt();
		
		//boolean f = (x%2==0);
		
		//System.out.print(x+" is equal to ");
		boolean a = (x%3==0);
		boolean b = (x%4==0);
		boolean c = (x%5==0);
		boolean d = (x%2==0);
		boolean e = (y%3==0);
		boolean f = (y%4==0);
		boolean g = (y%5==0);
		boolean h =  (y%2==0);
		if(d){
			System.out.println("\n" + x +(" IS divisble by 2!"));
		}
		else{
			System.out.println(x+(" is Not divisible by 2!"));
		}
		
		//if(t){
			//System.out.print(x+(" is divisible by "));
		//}
		
		if(a){
			System.out.println(x+ (" IS divisible by 3!"));
		}
		else{
			System.out.println(x + (" is NOT divisible by 3!"));
		}
		if(b){
			System.out.println(x + (" IS divisble by 4!"));
		}
		else{
			System.out.println(x+(" is NOT divisible by 4!"));
		}
		if(c){
			System.out.println(x +(" IS divisible by 5!\n"));
		}
		else{
			System.out.println(x+(" is NOT divisible by 5!\n"));
		}
		//else
		//{
		//	System.out.print(x + (" is not divisible by 3,4,5!"));
		//}
		if(h){
			System.out.println(y+(" IS divisible by 2!"));
		}
		else{
			System.out.println(y+(" is NOT divisible by 2!"));
		}
		
		if(e){
			System.out.println(y+(" IS divisible by 3!"));
		}
		else{
			System.out.println(y+(" is NOT divisible by 3!"));
		}
		if(f){
			System.out.println(y+(" IS divisible by 4!"));
		}
		else{
			System.out.println(y+(" is NOT divisible by 4!"));
		}
		if(g){
			System.out.println(y+(" IS divisible by 5!"));
		}
		else{
			System.out.println(y+(" is NOT divisible by 5!"));
		}
		
	}
}
