import java.util.*;

public class RunningAverage{
    /** The number of ratings included in the running average. */
    private int count;

    /** The average of the ratings that have been entered. */
    private double average;

    // There are no other instance variables.

    /** Creates a RunningAverage object.
    * Postcondition: count is initialized to 0 and average is
    * initialized to 0.0.
    */
    public RunningAverage(){
        /* implementation not shown */
    }

    /** Updates the running average to reflect the entry of a new
    * rating, as described in part (a).
    */
    public void updateAverage(double newVal){
        /* to be implemented in part (a) */
        double original = count*average;
        original = original+newVal;
        count = count +1;
        average = original/count;
        return;
    }


    /** Processes num new ratings by considering them for inclusion
    * in the running average and updating the running average as
    * necessary. Returns an integer that represents the number of
    * invalid ratings, as described in part (b).
    * Precondition: num > 0
    */
    public int processNewRatings(int num){
        /* to be implemented in part (b) */
        int round = 0;
        int b = num -1;
        double [] rate = new double [b];
        while(round<=num){
            double c = getNewRating();
            rate [round] = c;
             round = round+1;
        }
        round = 0;
        int negative = 0;
    while(round<=num){
        if(rate [round] <0){
            negative = negative +1;
        }
        round = round +1;
        
    }
    return negative;
    }

    /** Returns a single numeric rating. */
    public double getNewRating(){
        /* implementation not shown */
    }
}

