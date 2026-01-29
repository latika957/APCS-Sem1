package pkg;
import java.util.Scanner;
import java.util.Random;

	
public class Dog {
	String name;
	int age;
	String breed;
	public Dog() {
		
	}
	
	public void setBreed(String a){
		breed = a;
		return;
	}
		public static void setName(String a){
		String Name = a;
		return;
	}
	public static void setAge(int a){
		int Age = a;
		return;
	}
	
	public String getBreed(){
		return breed;
	}
	public boolean isSleeping(){
		int sleeping = (int)(Math.random()*1);
		if(sleeping == 1){
			return true;
		}
		if(sleeping!=1){
			return false;
		}
		return true;
	}
	public void bark(){
		System.out.println(name + (" barks."));
		return;
	}
}
