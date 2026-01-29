/*
 *	Author:  
 *  Date: 
*/

package pkg;
import java.util.Scanner;
import java.util.Random;


//public class BaseClass {
//	public BaseClass() {
		
	public class BaseClass{
	String color = "";
	int number = 0;
	String card = "";
	public void getCardInfo(BaseClass x){
		System.out.println(card +(". ") + color (", ")+ number);
	}
	public player(BaseClass arr[]){
		for(int i = 0; i<5; i++){
			 int rand = (int)(Math.random()*4);
        switch (rand){
            case 0: return "Blue";
            case 1: return "Red";
            case 2: return "Green";
        	case 3: return "Yellow";
            default: return "Yellow";
        }
        color = rand;
         int rand2 = (int)(Math.random()*16);
        switch (rand){
            case 0: return "One";
            case 1: return "Two";
            case 2: return "Three";
            case 3: return "Four";
            case 4: return "Five";
            case 5: return "Six";
            case 6: return "Seven";
            case 7: return "Eight";
            case 8: return "Nine";
            case 9: return "Ten";
            case 10: return "Zero";
            case 11: return "Skip";
            case 12: return "Reverse";
            case 13: return "Add Two";
            case 14: return "Add 4";
            case 15: return "Change Color";
            //case 16: return "";
            //case 17: return "Shuffle";
            default: return "Shuffle";
        }
        
        
		}
	}
}

//	}

//}
