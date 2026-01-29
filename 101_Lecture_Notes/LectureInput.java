/*
    Lecture note example - Input!!
*/
import java.util.Scanner;

class LectureInput{
    public static void main(String args[]) {
        // Your Code Goes here!
        Scanner sc = new Scanner(System.in);
        double item1price = 5.50;
        double item2price = 5.75;
        double item3price = 4.20;
        System.out.println("Welcom to Java Cafe");
        ///System.out.println("Coffee ☕ :: $t"m + i1emrice ); 
        System.out.println("Coffee☕   : $" + item1price);
        System.out.println("Bubble Tea 🧋 : $" + item2price);
        System.out.println("Strawberry Shortcake 🍰 : $" + item3price);
        
        System.out.println();
        System.out.println("Whats the name for the order?");
        String name = sc.nextLine();
        System.out.println("How many coffees would you like?");
        int quant1 = sc.nextInt();
        System.out.println("How many bubble teas would you like?");
        int quant2 = sc.nextInt();
        System.out.println("How many strawberry shortcakes would you like?");
        int quant3 = sc.nextInt();
        
        double total1 = item1price * quant1;
        double total2 = item2price * quant2;
        double total3 = item3price * quant3;
        double total = total1 + total2 + total3;
        System.out.println("Your total currently is : $" + total);
        System.out.println("What percent would you like to tip?");
        double tipPercent = sc.nextDouble();
        double tip = total * (tipPercent/100);
        double grandTotal = tip+total;
        System.out.println(name + " Receipt : ");
        System.out.println(quant1 + " X Coffee = " + total1);
        System.out.println(quant2 + " X Bubble Tea = " + total2);
        System.out.println(quant3 + " X Strawberry Shortcake = " + total3);
        System.out.println("Tip(" + tipPercent + ") = $" + tip);
        System.out.println("Total = $" + grandTotal);
	}
}
