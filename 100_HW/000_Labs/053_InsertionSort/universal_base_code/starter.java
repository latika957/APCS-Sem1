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
		int a =0;
		int k =0;
		for(int i =0; i<200; i++){
			arr[i] = (int)(Math.random()*100);
		}
		int b = 0;
		//int a =0;
		for(a = 1; a<arr.length; a++){
		k = arr[a];
		b=a-1;
		while(b>=0 && arr[b]>k){
			arr[b+1] = arr[b];
			b=b-1;
		}
		}
		arr[b+1] = k;
	
	for(int i =0; i<arr.length; i++){
		System.out.print(arr[i] + " ");
	}


	}

}
