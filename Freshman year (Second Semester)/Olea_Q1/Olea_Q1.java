package olea_q1;

class Clock {
    
    //  Attributes.
    int h, m, s;
    
    //  Setting attributes separatedly for time conversions.
    void setHours(int hours){
        this.h = hours;
    }
    void setMinutes(int minutes){
        this.m = minutes;
    }
    void setSeconds(int seconds){
        this.s = seconds;
    }
    
    //  Getting attributes separatedly.
    int getHours(){
        return h;
    }
    int getMinutes(){
        return m;
    }
    int getSeconds(){
        return s;
    }
    
    //  Telling time by a constructor.
    Clock(int hours, int minutes, int seconds){
        this.h = hours;
        this.m = minutes;
        this.s = seconds;
        System.out.println("Current Time: " + this.h + " hours, "
                          + this.m + " minutes, " + this.s + " seconds");
    }
}

public class Olea_Q1 {
    
    public static void main(String[] args) {
        //  A class object for creating a 24 hour clock.
        Clock rt = new Clock(5, 14, 35);
        
        /*
            By using the setter methods, we can set the required variables individually.
            And the getter methods makes code comprehensible. It separates the idea of initiallizing
            and calling.
        */
        
        //  Sets the required attribute:
        rt.setSeconds(13000);
            //  Calls a method and converts to a simpler variable.
            int secToMin = secondsToMinutes(rt.getSeconds());
        //  Prints out the manipulated value.
        System.out.println(rt.getSeconds() + " seconds to minutes: " + secToMin + " minutes");
        
        rt.setSeconds(7600);
            int secToHr = secondsToHours(rt.getSeconds());
        System.out.println(rt.getSeconds() + " seconds to hours: " + secToHr + " hours");
        
        rt.setMinutes(32);
            int minToSec = minutesToSeconds(rt.getMinutes());
        System.out.println(rt.getMinutes() + " minutes to seconds: " + minToSec + " seconds");
    
        rt.setHours(5);
            int hrToSec = hoursToSeconds(rt.getHours());
        System.out.println(rt.getHours() + " hours to seconds: " + hrToSec + " seconds");
        
        rt.setHours(2);
            int hrToMin = hoursToMinutes(rt.getHours());
        System.out.println(rt.getHours() + " hours to minutes: " + hrToMin + " minutes");
    }
    
    //  Time convertion operations.
    public static int secondsToMinutes(int seconds){
        int minutes = seconds / 60;  
        return minutes;
    }
    public static int secondsToHours(int seconds){
        int hours = (seconds / 60) / 60;
        return hours;
    }
    public static int minutesToSeconds(int minutes){
        int seconds = minutes * 60;
        return seconds;
    }
    public static int minutesToHours(int minutes){
        int hours = minutes / 60;
        return hours;
    }
    public static int hoursToSeconds(int hours){
        int seconds = (hours * 60) * 60;
        return seconds;
    }
    public static int hoursToMinutes(int hours){
        int minutes = hours * 60;
        return minutes;
    }
}