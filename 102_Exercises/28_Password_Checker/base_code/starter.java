import java.util.*;
import java.io.*;

class starter {
	public static void main(String args[]) throws Exception {
		//Creating File instance to reference text file in Java
        File text = new File("./passwords.txt");			// This file must be in the same folder as your java/class files.
     
        //Creating Scanner instance to read File in Java
        Scanner numLines = new Scanner(text);			// Scanner for counting number of lines
        Scanner sc = new Scanner(text);					// New Scanner for taking in the lines.
     
	 	// Count number of lines in text file.
		int count = 0; 
		int count1 = 0;
		int count2 =0;
		
        while(numLines.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
			numLines.nextLine();
            count++;
        }  
		
		String [] passwords = new String[count];		// This is the array you will be using.

        //Reading each line of the file using Scanner class
		int i = 0;
        while(sc.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
            String line = sc.nextLine();
            passwords[i] = line;
			i++;
        }  

		/* ----------------------------------------------------------------------------------------- */
		// Start here, use the array passwords
	
    
		for(int a = 0; 0<= passwords.length; a++){
		    if((passwords[a].length()>=8) && (passwords[a].contains("!")) || (passwords[a].contains("@")) || (passwords[a].contains("#"))||(passwords[a].contains("$"))||(passwords[a].contains("%"))||(passwords[a].contains("^"))||(passwords[a].contains("&"))||(passwords[a].contains("*"))||(passwords[a].contains("("))||(passwords[a].contains("!")))){
		      count++;  
		    }
		    else if(passwords[l].length() >= 8){
		        count1++;
		    }
		    else if((passwords[a].contains("!")) || (passwords[a].contains("@")) || (passwords[a].contains("#"))||(passwords[a].contains("$"))||(passwords[a].contains("%"))||(passwords[a].contains("^"))||(passwords[a].contains("&"))||(passwords[a].contains("*"))||(passwords[a].contains("("))||(passwords[a].contains("!")))){
		        count2++;
		    }
		}
		System.out.println("There are " + count1 + " of a strength of 1 with 8 characters.");
		System.out.println("There are " + count2 + " of a strength of 2 with a special symbol.");
		System.out.println("There are " + count + " with both strength.");
		int last = count+count1 + count2;
		last = passwords.length - last;
		System.out.println("There are " + last + " with no strengths.");
    
    
	}
}
