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
		Scanner sc = new Scanner(System.in);
		System.out.println("How many rows would you like in your array?");
		int rows = sc.nextInt();
		double average2 = 0.0;
		System.out.println("How many columns would you like in your array?");
		
		int columns = sc.nextInt();
	int [][] arr = new int [rows][columns];
		double average = 0.0;
		int row2 = arr.length;
		int column2 = arr[0].length;
		for(int i = 0; i<row2; i++){
			for(int l = 0; l<column2; l++){
				arr[i][l] = (int)(Math.random()*10);
			}
		}
		printit(arr);

		System.out.println("---------------");
		System.out.println("What row would you like a average of?");
		int r = sc.nextInt();
		average = getaverage(arr, r);
		average2 = averageAll(arr);
		
		
			System.out.println("The average of the row is : " + average2);
	
		 average = average/(rows*columns);
		System.out.println("The average of this array is : " + average);
	

		
	}
	public static void printit(int arr[][]){
				System.out.println("---------------");
			for(int i = 0; i<arr.length; i++){
			for(int l = 0; l<arr[0].length; l++){
				System.out.print(arr[i][l] + " ");
			
			}
			System.out.println();
		}
	}
	public static double getaverage(int arr[][], int r){
		int average2 =0;
		int column2 = arr[0].length;
			for(int l = 0; l<arr[0].length; l++){
				 average2 = average2 + arr[r][l];
			}
			return average2/(column2);
	}
		public static double averageAll(int arr[][]){
			double average = 0.0;
		for(int i = 0; i<arr.length; i++){
			for(int l = 0; l<arr[0].length; l++){
				average = average+ arr[i][l];
			}
		   
		}
		return average/(arr[0].length * arr.length);
		}
}
