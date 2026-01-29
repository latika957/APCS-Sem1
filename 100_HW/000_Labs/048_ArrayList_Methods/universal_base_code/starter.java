/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		// Your code goes below here
		BaseClass test = new BaseClass();
		System.out.println("Please enter how many values you want in the ArrayList : ");
		int example = sc.nextInt();
		ArrayList <Integer> arr = new ArrayList <Integer>();
		for(int i = 0; i<example; i++){
			arr.add(i, (int)(Math.random()*100+1));
//arr[i] = (int)(Math.random()*100+1);
		}
		toStringArrayList(arr);
		System.out.println("The average of the ArrayList is : " + getArrayListAverage(arr));
		System.out.println("The maximum of the ArrayList is : " + getArrayListMax(arr));
		System.out.println("The minimum of the ArrayList is : " + getArrayListMin(arr));

	}
	public void toStringArrayList(ArrayList<Integer> arr){
		System.out.println("---------------");
		for(int i = 0; i< Integer.MAX_VALUE; i++){
		// 	if(arr[i] == 0){
		// 		example = i-1;
		// 	}
		// }
		for(int i = 0; i<example; i++){
			System.out.print(arr[i]);
		}
		System.out.println("--------------");
	}
	
	public int getArrayListAverage(ArrayList<Integer> arr){	
		int average = 0;
	// 	for(int i = 0; i< Integer.MAX_VALUE; i++){
		// 	if(arr[i] == 0){
		// 		example = i-1;
		// 	}
		// }
		for(int i = 0; i<example; i++){
		average = average + arr[i];	
		}
		average = average/example;
		return average;
	}
	public int getArrayListMax(ArrayList<Integer> arr){
		// 	for(int i = 0; i< Integer.MAX_VALUE; i++){
		// 	if(arr[i] == 0){
		// 		example = i-1;
		// 	}
		// }
		int max = 0;
		for(int i = 0; i<example; i++){
			if(arr[i]>max){
				max = arr[i];
			}
		}
		return max;
	}
	
		public int getArrayListMin(ArrayList<Integer> arr){
		// 		for(int i = 0; i< Integer.MAX_VALUE; i++){
		// 	if(arr[i] == 0){
		// 		example = i-1;
		// 	}
		// }
		int min = Integer.MAX_VALUE;
		for(int i = 0; i<example; i++){
			if(arr[i]<min){
			min = arr[i];	
			}
		}
		return min;
	}
}
