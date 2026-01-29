/*
   * Author:
   * Date:
   * Collaborator(s):
*/
import java.util.Scanner;
class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		// System.out.println("Enter a sentence.");
		// String sent = sc.nextLine();
		// System.out.println("Your sentence is pig latin is : ");
		// for(int i = 0; i < sent.length(); i++){
		// 	if(i.equals(" a")) || (i.equals(" e")) || (i.equals(" i")) || (i.equals(" o")) || (i.equals(" u")))({
		// 		System.out.print(sent.substring(i,(sent.indexOf(" ", i))) + " - way");
		// 	}
		// 	for(int i =0; (i.equals("a")) || (i.equals("e")) || (i.equals("i")) || (i.equals("o")) || (i.equals("u")); i++){
		// 		System.out.println(sent.substring(i,(sent.indexOf(" ", i))) + " - ");
		// 	}
		// }
		System.out.println("Enter a sentence.");
		String main = sc.nextLine();
	// 	String [] normal = new String [main.length()];
	// 	for(int i = 0; i<main.length(); i++){
	// 		if(main.substring(i,i+1).equals("I ")){
	// 			System.out.println(" I - way");
	// 			main = main.substring(i, i+1);
	// 		}
	// if((main.substring(0,i+1).equals(" a")) || (main.substring(0,i).equals(" e")) || (main.substring(0, i).equals(" i")) || (main.substring(0, i).equals(" o")) || (main.substring(0, i).equals(" u"))){
	// 			normal[i] = main.substring(i,i+1);
	// 			main = main.substring(i+1);
	// 		}
	// if(!((main.substring(0,i+1).equals(" a")) || (main.substring(0,i).equals(" e")) || (main.substring(0, i).equals(" i")) || (main.substring(0, i).equals(" o")) || (main.substring(0, i).equals(" u")))){
	// 			System.out.print(main.substring(0, (main.indexOf(" "))));
	// 		for(int l = 0; l< normal.length; l++){
	// 			System.out.print(normal[i-1] + "-ay");
	// 		}
	// 		}
	// 	}
	 String letter = "";
	 String word = "";
	String ans = "";
	String last = main.substring(main.lastIndexOf(" "));
	while(main.indexOf(" ") != 1){
		int space = main.indexOf(" ");
		 word = main.substring(0, space);
		main = main.substring(space+1);
		if(word.indexOf("a") ==0 || word.indexOf("e") ==0 || word.indexOf("i") ==0 || word.indexOf("o") ==0 || word.indexOf("u") ==0){
		System.out.print(word + "-ay" + " ");
		
	}
	else if(word.indexOf("a") ==2 || word.indexOf("e") ==2 || word.indexOf("i") ==2 || word.indexOf("o") ==2 || word.indexOf("u") ==2){
		letter = word.substring(0,1);
		ans = word.substring(1);
		System.out.print(ans+ "-" + letter + "ay" + " ");
		
	}
	else {
		letter = word.substring(0,1);
		ans = word.substring(1);
		System.out.print(ans +"-" + letter +"ay ");
		
	}
	}
	if(word.indexOf("a") ==0 || word.indexOf("e") ==0 || word.indexOf("i") ==0 || word.indexOf("o") ==0 || word.indexOf("u") ==0){
		System.out.print(word + "-ay" + " ");
		
	}
	else if(word.indexOf("a") ==2 || word.indexOf("e") ==2 || word.indexOf("i") ==2 || word.indexOf("o") ==2 || word.indexOf("u") ==2){
		letter = word.substring(0,1);
		ans = word.substring(1);
		System.out.print(ans+ "-" + letter + "ay" + " ");
		
	}
	else {
		letter = word.substring(0,1);
		ans = word.substring(1);
		System.out.print(ans +"-" + letter +"ay ");
		
	}
	}
}
