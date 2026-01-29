/*
	Author:
	Date:
*/
import java.util.*;
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please input a sentence : ");
		String word = sc.nextLine();
		//translate(word);
		while(word.indexOf(" ") != -1){
			String la = word.substring(0, word.substring(i,i+1));
		}
		
	}
	public static void translate(String x){
		String done = x.substring(0,1).toLowerCase();
		x.indexOf(" ");
		for(int i = 1; i< x.length(); i++){
			String letter = x.substring(i,i+1);
			String ans = "";
			// if(x.substring(i,i+1) == " "){
			// 	done = done + " ";
			// 	x= x.substring(i);
			//}
			if(i%2 == 0){
				// done = done + x.substring(i, i+1).toLowerCase();
				// //i++;
				// 	x= x.substring(i);
				letter = letter.toLowerCase();
				ans = ans+1;
			}
				if(i%1 == 0){
					letter = letter.toUpperCase();
					ans = ans+letter;
				// done = done + x.substring(i, i+1).toUpperCase();
				// //i++;
				// 	x= x.substring(i);
			}
			System.out.println(done);
		}

	
	}
	


