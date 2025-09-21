package olea_q1;

public class Clock {
    
    int h, m, s;
    
    void setHours(int hours){
        this.h = hours;
    }
    void setMinutes(int minutes){
        this.m = minutes;
    }
    void setSeconds(int seconds){
        this.s = seconds;
    }
    
    int getHours(){
        return h;
    }
    int getMinutes(){
        return m;
    }
    int getSeconds(){
        return s;
    }

    Clock(int hours, int minutes, int seconds){
        this.h = hours;
        this.m = minutes;
        this.s = seconds;
        System.out.println("Current Time: " + this.h + " hours, "
                          + this.m + " minutes, " + this.s + " seconds");
    }
}
