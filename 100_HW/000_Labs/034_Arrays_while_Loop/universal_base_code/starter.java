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
	int round = 0;
	int [] nums = new int [999];
	while(round < 999){
		nums[round] = (int)(Math.random()*1000+1);
		System.out.println(nums[round]);
		round = round +1;
	}

		
	}
}
