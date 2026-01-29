/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		// Your code goes below here
		BaseClass test = new BaseClass();
	int [] loop = new int [10];
	int round = 0;
	int value = 9;
	while(round<=9){
		if(round==10){
			break;
		}
		loop[round] = value;
		System.out.println(value + (", "));
		value = value - 1;
		round = round + 1;
	}

		
	}
}
