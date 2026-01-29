/*
 *	Author:  
 *  Date: 
*/

package pkg;
import java.util.Scanner;
import java.util.Random;


public class PooleDwarf {
	private String name;
	private int age;
	int loop;
		String name1;
		String name2;
		String name3;
		String name4;
		String name5;
		String name6;
		String name7;
		int age1;
		int age2;
		int age3;
		int age4;
		int age5;
		int age6;
		int age7;

	public PooleDwarf() {		// Default Constructor
		name = new String("");
		age = 0;
	}

	public PooleDwarf(String name, int age){
	
		// Complete this constructor
		while(loop<8){
		
		if(loop ==1){
		name1 = name;
		age1 = age;
		loop=loop+1;
		}
		if(loop == 2){
		name2 = name;
		age2 = age;
		loop = loop+1;
		}
		if(loop == 3){
		name3 = name;
		age3 = age;
		loop=loop+1;
		}
		if(loop == 4){
		name4 = name;
		age4 = age;
		loop = loop+1;
		}
		if(loop == 5){
		name5 = name;
		age5 = age;
		loop = loop+1;
		}
		if(loop == 6){
		name6 = name;
		age6 = age;
		loop=loop+1;
		}
		if(loop == 7){
		name7 = name;
		age7 = age;
		loop=loop+1;
		}
		return;
	}
	}
	/*	Accessor Methods */
	public String getName(int a){
		if(a == 1){
			return name1;
		}	
		if(a == 2){
			return name2;
		}	
		if(a == 3){
			return name3;
		}	
		if(a == 4){
			return name4;
		}	
		if(a == 5){
			return name5;
		}	
		if(a == 6){
			return name6;
		}	
		if(a == 7){
			return name7;
		}
	

	public int getAge(int a){
	return a;
	}

	/*	Mutator Methods	*/
	public void setName(String nane){
		// Fix this method
	}
	
	public void setAge(String age){
		// Fix this method
	}

	public boolean isSameName(String name){
		// Complete this method
		return true;    //NEEDS IF STATEMENTS FOR RETURN VALUE!!!
	}
}

