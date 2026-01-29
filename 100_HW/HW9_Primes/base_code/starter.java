/*
 *	Author:
 *  Date:
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
			Scanner sc = new Scanner(System.in);
			boolean num3;

		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		System.out.print("Input a number and we will print out every prime until that number : ");
		//System.out.println("main");        //delete
		int num1 = sc.nextInt();
		
		if(num1 ==1 || num1==2){
					//System.out.println("printing primes"+num1);   //delete
					return;
		}
		
		num3 = checkPrimes(num1);
				//System.out.println(num3);        //delete

		if(num3 == true){
					//System.out.println("if statement in main");        //delete

			num1 = printPrimes(num1);
					//System.out.println("printing primes");        //delete

		}
	}
	static public boolean checkPrimes(int num1){
		int num2 = 2;
				//System.out.println("in check primes");        //delete

		//int num3 = 0;
		while(num2 < num1){
					//System.out.println("whiles statement " + num2);        //delete
			if(num1%num2 == 0) {
			return false;
		}
		else if(num1%num2 != 0){
					//System.out.println("doesnt equal 0 in checker");        //delete

			num2 = num2 +1;
		}
	} 
			//System.out.println("return"+num1+    +num2);        //delete

	return true;
}
static public int printPrimes(int num1){
		int num2 = num1-1;
		int num4 = 2;
		//num1 = num1-1
				//System.out.println("prime print");        //delete

		//int num3 = 0;
		while((num2 < num1)&&(num2>0)){
					//System.out.println("first while statement");        //delete

			//while(true){
				if(num2%num4 == 0) {
						//System.out.println("does equal 0 in print");        //delete

			//System.out.println(num2);
			num2 = num2-1;
			}
		if(num2%num4 != 0){
					//System.out.println("doesnt equal 0 in print"); //delete
					System.out.println(num2);

			num2=num2-1;
		}
			
		

	} 
	return num1;
}
}