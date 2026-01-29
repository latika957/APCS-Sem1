/*
 *	Author:
 *  Date:
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		int [] loop1 = new int [1000];
		int round = 0;
		int printed = 3;
		while(round<=999){
			if(round>999){
				break;
			}
			loop1[round] = printed;
			System.out.print(printed +(", "));
			printed = printed +3;
			round = round +1;
			
		}
		System.out.println();
		System.out.println("--------------------------------------------------------");
		System.out.println();
		int [] loop2 = new int [1001];
		round = 0;
		printed = 1000;
		while(round <= 1000){
			if(round > 1000){
				break;
			}
			loop2[round]= printed;
			System.out.print(printed + (", "));
			printed = printed - 1;
			round = round+1;
		}
		 
	}
}
