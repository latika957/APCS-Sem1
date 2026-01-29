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
		//BaseClass test = new BaseClass();
		int [] arr = new int [100];
		//System.out.println((" length")+(arr.length));
		for(int round = 0; round<arr.length; round++){
			arr[round] = (int)(Math.random()*100 + 1);
		}
		toStringArray(arr);
			System.out.println(("The average of the 100 numbers is : ") + getArrayAverage(arr));
			System.out.println(("The minimum is : ") + getArrayMin(arr));


		
	}
	public static void toStringArray(int [] x){
		for(int i = 0; i<100; i++){
			System.out.println(x[i]);
		}
	}
    public static int getArrayAverage(int [] x ){
    	int y = 0;
    	for(int i = 0; i<100; i++){
    		y = y+x[i];
    		// return y/x.length;
    	}
    	return y/x.length;
    }
    public static int getArrayMin(int [] x){
    	int y = Integer.MAX_VALUE;
    	for(int i = 0; i<100; i++){
    		if(x[i]<y){
    			y = x[i];
    		}
    	}
    	return y;
    }
   public static int getArrayMax(int [] x){
		
   }
}
