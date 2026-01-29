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
		int [][] arr = new int [4][5];
		int a = 1;
		int average = 0;
		int rows = arr.length;
		int columns = arr[0].length;
		for(int i = 0; i<rows; i++){
			for(int l = 0; l<columns; l++){
				arr[i][l] = a;
				a++;
			}
			a=1;
		}
		
			for(int i = 0; i<rows; i++){
			for(int l = 0; l<columns; l++){
				System.out.print(arr[i][l] + " ");
			
			}
			System.out.println();
		}
		
	
		for(int i = 0; i<rows; i++){
			for(int l = 0; l<columns; l++){
				average = average+ arr[i][l];
			}
		   
		    
		}
		 average = average/(rows*columns);
		System.out.println("The average of this array is : " + average);
	}
}
