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
		int min = Integer.MAX_VALUE;
		int range = (int)(Math.random()*(201-51)+51);
		int [] arr = new int [range];
		System.out.println(("There are ") + range + (" elements."));
		for(int round1=0; round1<(arr.length);round1++){
					arr[round1] = (int)(Math.random()*101+1);
		}
		int average = 0;
		for(int round = 0; round<arr.length; round++){
			average = arr[round] + average;
		}
		average = average/(arr.length +1);
		System.out.println(("The average is :") + average);

		
		for(int round1 = 0; round1<(range-1); round1++){
			if(round1<min){
				min = arr[round1];
		}
		}
		// for(int round = 0; round<min;){
		// 	 min = arr[round];
		// }
		System.out.println(("The Minimum is : ") + min);
		int max = Integer.MIN_VALUE;
		for(int round1 = 0; round1<(range-1); round1++){
			if(round1>max){
				max = arr[round1];
		}
		}
		System.out.println(("The max is : ") + max);
	}
}
