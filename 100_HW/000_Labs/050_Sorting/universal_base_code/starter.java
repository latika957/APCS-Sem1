/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		// Your code goes below here
		//BaseClass test = new BaseClass();
		int [] arr = new int [200];
		for(int i =0; i<200; i++){
			arr[i] = (int)(Math.random()*101);
		}
		for(int l = 0; l<arr.length; l++){
			for(int i = 0; i< arr.length-l-1; i++){
				if(arr[i]>arr[i+1]){
					int temp = arr[i];
					arr[i] = arr[i+1];
					arr[i+1] = temp;
				}
			}
		}
		for(int i =0; i<200; i++){
			System.out.print(arr[i] + " ");
		}



	}
}
