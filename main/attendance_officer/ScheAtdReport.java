package attendoff;

import General.Schedule;


import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;


public class ScheAtdReport {
    
    
    
    Schedule sche;
    private int present = 0;
    private int absent =0;
    private int late = 0;
    
    
    public ScheAtdReport(){}
    public ScheAtdReport(Schedule sche){
        this.sche = sche;
    }
    //this ocnstructor is need to reduce the time to obtain the attendances..
    // So instead of reread all the file all again, I just read it once and load it here..
    public ScheAtdReport(int present, int absent, int late){
        this.present = present;
        this.absent = absent;
        this.late = late;
        
                
    }
    
    //=========================     GETTERS         =================================================================
    
    public int getPresent(){
        return present;
    }
    public int getAbsent(){return absent;}
    public int getLate(){return late;}
    
    
    // ==================       LOGIC           ===================================================================
    
    
    
    // ==============================   STUDENT PART    =============================================================
    
    //can be use for both sche and student
    public static double attRate(int present, int total){ //maybe set inside GUI set the present = calcstupresent();?
        try{
            return (double) present / total * 100;
        }catch (ArithmeticException e){
            System.out.println("cannot be divided by zero");
            return 0;
        }
        
    }

    /*=============================================================================================
                                SCHEDULE PART
    */
    
    
        //attendance per schedule

    //calc sche attendance status
    public ScheAtdReport calcScheAttendance(){
        List<String> existed = new ArrayList<>();
        
        for(Attendance s : Attendance.getScheduleAttendance(Attendance.loadAtd(), sche.getID())){ //this return 1 scheID with different students
            
            //check in case there is a double attendance for 1 schedule
            if(existed.contains(s.getStudent().getId())){
                return new ScheAtdReport();
            }
            switch(s.getStatus()){
                case AttendStats.PRESENT -> present++;
                case AttendStats.ABSENT -> absent++;
                case AttendStats.LATE -> late++;
            }
            existed.add(s.getStudent().getId());
        }
        
        return new ScheAtdReport(this.present, this.absent, this.late);
    }
    
    public double scheAttRate(){
        return (double)attRate(present + late, present + absent + late);
    }

}
