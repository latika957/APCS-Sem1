/*
 *	Author:  
 *  Date: 
*/

import java.util.*;
import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		/*
			Create a program that creates a crossword puzzle hiding 1 word given by the user!

			1. Take a word from the user
			2. Create a 2D String array with a size of 5 larger than the word size in both directions
			3. Choose what direction the word should hide in
				- Vertical, Horizontal, Diagonal
				- EXTRA: Choose if the word should hide forward or backwards
			4. For each letter in the word, hide it into a spot in the 2D array
				- This spot should be chosen randomly within the bounds of the 2D array
			5. Once the word is stored in the array, fill up the rest of the array
				- Note what value is stored in the String array and replacing non-filled values with random letters
				- Given the letters array, choose a random letter to populate it with
			6. Print out the crossword puzzle!
			7. Ask a friend to find the word!
		*/
		String[] letters = {
            "a","b","c","d","e","f","g","h","i","j",
            "k","l","m","n","o","p","q","r","s","t",
            "u","v","w","x","y","z"
        };
		int la =0;
		int c=0;
		System.out.println("Please enter the word you would like to hide in the crossword : ");
		String word = sc.nextLine();
		int len = word.length();
		String [][] arr = new String [len+5][len+5];
		//int ran = (int)(Math.random()*3+1);
		if(true){
			int b = (int)(Math.random()*len+5-len);
			// int c = 0;
			int a =(int)(Math.random()*(len+5));
		for(int i = 0; i<= a; i++){
			arr[i][c] = letters[(int)(Math.random()*letters.length)];
			 la = 0;
			c++;
			if(c == b){
			//int ra = (int)(Math.random()*arr[0]*len+5-len);
			for(int g = 0; g<len; g++){
				//arr[g][c] = letters[(int)(Math.random*letters.length)];
				arr[g][c] = word.substring(g,g+1);
				la =g;
				
			}
			}
			}
			// for(int d = 0; d<len; d++){
			// 	arr[la++][ra] = (word.substring(d--,d));
			// }
			}
			for(int da = c+1; da<arr[0].length; da++){
			for(int i = la+1; i< arr.length; i++){
				
			arr[i][c] = letters[(int)(Math.random()*(letters.length-1))];
			 la = 0;
			c++;
		}
		}
		
		
		System.out.println();	
		System.out.println();	
		System.out.println();	
		System.out.println();	
		System.out.println();
		
			for(int da = 0; da<arr[0].length; da++){
			for(int i = 0; i< arr.length; i++){
				
			System.out.print(arr[i][da]);
		}
		System.out.println();
		}
		
		
		}
}
