/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package system.attendance_office;

import java.util.List;

/**
 *
 * @author ASUS
 */
public class AtdReport {
    
    private int present = 0;
    private int absent =0;
    private int late =0;
    public AtdReport(){
        this.present =0;
        this.late=0;
        this.absent=0;
    }
    
    public AtdReport(int present, int absent, int late){
        this.present = present;
        this.absent = absent;
        this.late = late;
        
    }
    
    public int getPresent(){
        return present;
    }
    public int getAbsent(){return absent;}
    public int getLate(){return late;}
    
    
    public AtdReport calcAttendance(List<Attendance> atdList){
        
        int pres =0, abs =0, latee= 0;
        
        for(Attendance s : atdList){ //this return 1 scheID with different students
            
            switch(s.getStatus()){
                case AttendStats.PRESENT -> pres++;
                case AttendStats.ABSENT -> abs++;
                case AttendStats.LATE -> latee++;
            }
            
        }
        
        return new AtdReport(pres, abs, latee);
    }
        
    private double attRate(int present, int total){ //maybe set inside GUI set the present = calcstupresent();?
        try{
            return (double)present / total * 100 ; //late already included with present
        }catch (ArithmeticException e){
            System.out.println("zero division detected");
            return 0;
        }   
    }
    public double ScheAttRate(){
        return attRate(present+late, present+absent+late);
    }
    
    public double StudentAttRate(){
        //PUT ON CONSIDERATION
        int totalSche = present+late+absent;
        int additionalAbsent = absent + late/3;
        
        // Okay,... just in case.. 
        // 3 lates will be converted to 1 absent. the 1 late will be turned to absent, while the other 2 late will be added as PRESENT.. I mean it's kinda logical..
        
        return attRate(totalSche - additionalAbsent, totalSche);
    }
}
