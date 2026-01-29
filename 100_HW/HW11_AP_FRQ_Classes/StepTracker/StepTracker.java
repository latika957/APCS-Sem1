public class StepTracker(int steps){
    int steps = steps;
    int days;
public int activeDays(){
    return days;
}
public double averageSteps(){
    if(dsys == 0){
        return 0.0;
    }
    return steps/days;
}
public void addDailySteps(int a){
    if(a>=10000){
        days= days+1;
    }
}
}