/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		// Your code goes below here
		BaseClass test = new BaseClass();
		int [] arr = new int [200];
		for(int i =0; i<200; i++){
			arr[i] = (int)(Math.random()*101);
		}
		for(int a = 0; a<arr.length; a++){
			int min = a;
			for(int i = a+1; i<arr.length; i++){
				if(arr[i]<arr[min]){
					min = i;
				}
			}
			int temp = arr[a];
			arr[a] = arr[min];
			arr[min] = temp;
		}
		for(int i =0; i<200; i++){
			System.out.print(arr[i] + " ");
		}

	}
}
