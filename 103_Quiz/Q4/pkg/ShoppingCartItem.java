package pkg;
import java.util.*;

public class ShoppingCartItem {
    private int amount;
    private double price;
    private String item;
    public ShoppingCartItem(){
        amount = 0;
        price = 0.0;
        item = "Nothing";
    }
    public ShoppingCartItem(String a, double b, int c){
        item = a;
        price = b;
        amount = c;
        
    }
    public void cartToString(){
        //a = amount
        //price = 0.0;
        //item = " Nothing";
        System.out.println(("You have ") + amount + (" of ") + item + (" for $") + price + (" each."));
        return;
        
    }
    public String getItemName(){
        return item;
    }
    public int getQuantity(){
        return amount;
    }
    public double getTotalCost(){
        return price*amount;
    }
    //public static void cart
    public double getTotalWithTax(){
        return ((price*amount)*0.12)+(price*amount);
    }
    public double quantityToCostCalculator(int a){
        return (price*a);
    }
    public boolean compareItemCost(ShoppingCartItem a){
        if(this.price<a.getTotalCost()){
            return true;
        }
        else{
            return false;
        }
    }
    

}
