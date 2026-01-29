/*
    Lecture note example - Random!!
*/

class LectureRandom{
    public static void main(String args[]) {
        // Your Code Goes here!
     
        System.out.println(Math.random()*5);
        System.out.println(Math.random()*20+15);
        System.out.println(Math.random()*1051+1472);
        System.out.println((int)(Math.random()*855-342));
        //System.out.println((int)(Math.random())*45+30*80+80);
	
        int x = (int)(Math.random()*45+30);
        int y = (int)(Math.random()*80+80);
        System.out.println((int)(Math.random()*(x-y)+x));
    }
}
