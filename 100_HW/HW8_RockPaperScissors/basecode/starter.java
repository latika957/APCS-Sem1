/*
 *	Author:
 *  Date:
 *	Collaborator(s):
*/

import java.util.Scanner;

class starter {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

            System.out.println("Would you like to play the computer? (yes/no/done)");
            String reply = sc.nextLine();
            
         while(true){
             if(reply.equals("done")){
        break;
        }
        if(reply.equals("yes")){
            System.out.println("--------------------------------------------------------------");
            System.out.println("Please enter rock/paper/scissors:");
            String game = sc.nextLine();
            int random = (getObject());
            System.out.println(compare2(random, game));
        }
        if(reply.equals("no")){
        System.out.println("How many times should the computer play itself?");
        int number = sc.nextInt();

        int number2 = 1;
        int tie = 0;
        int win1 = 0;
        int win2 = 0;
        
        while(number2<=number){

            int random = (getObject());
            int game = (getObject());
            if(random==game){
                tie = tie +1;
            }
            if((random == 1)&&(game == 0)){
                win1 = win1+1;
            }
            if((game==1)&&(random == 0)){
                win2 = win2+1;
            }
            if((random == 1)&&(game == 2)){
                win2 = win2+1;
            }
            else{
                win1 = win1+1;
            }
            if((random == 0)&&(game == 2)){
                win2 = win2+1;
            }
            else{
                win1 = win1 +1;
            }
            
            number2 = number2 +1;
        }
        reply ="done";
        }
        


    }
       
    
     }
    public static int getObject(){
        int x = ((int)(Math.random()*3-1));
        return x;
    }
    public static int compare2(int random, String game){
        int y = 0;
        if(game.equals("rock")){
            y  = 0;
        }
        if(game.equals("paper")){
            y = 1;
        }
        if(game.equals("scissors")){
            y = 2;
        }
        if(random>y){
            System.out.println("You Lost! ):");
            return y;
        }
        if(random<y){
            System.out.println("You Won! (:");
            return y;
        }
        if(random == y){
            System.out.println("You tied!");
            return y;
        }
    return y;
    }
}
