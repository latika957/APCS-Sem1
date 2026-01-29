/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		// Your code goes below here
		Warrior[] warrior = new Warrior [100];
		Wizard[] wizard = new Wizard [100];
	for(int i = 0; i<100; i++){
		warrior[i] = new Warrior();
	}
	for(int i = 0; i<100; i++){
		wizard[i] = new Wizard();
	}
	//System.out.println(name + (" Strikes for ") + attack + (" damage on ") + warrior(name));
	//attack("Gimli");
	int i = 0;
	int x = 0;
	int warriornum = 100;
	int wizardnum = 100;
	while((warriornum>0)&&(wizardnum>0)){
		wizard[x].attack(warrior[i]);
		if(wizard[i].isDead()){
			i++;
			warriornum--;
		}
		if(i==100){
			break;
		}
		warrior[i].attack(wizard[x]);
		if(wizard[x].isDead()){
			wizardnum--;
			x++;
		}
	}
	if(warriornum>wizardnum){
		System.out.println(("Warriors won with ") + warriornum+(" left in their army."));
	}
	else if(wizardnum>warriornum){
		System.out.println(("Wizards won with ") + wizardnum+ (" left in their army."));
	}
	
	
	
// 	while(true){
// 		// if(Warrior.health == 0){
// 		// 	i = i++;
// 		// }
// 	 System.out.println(wizard[0].attack(warrior[i]));
// 	 System.out.println(warrior[0].attack(wizard[i]));
// 	}
	}
 }
