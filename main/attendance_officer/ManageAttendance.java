package attendoff;

import General.MAClass;
import General.ScheStats;
import General.Schedule;
import Util.CRUD;
import Util.FileMenu;
import Util.WriteFile;
import attendoff.Booking.BookStats;
import instructor.AttendanceOfficer;
import instructor.Repository;
import instructor.Student;
import java.io.File;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;


package attendoff;


import General.ScheStats;
import General.Schedule;
import Util.CRUD;
import Util.FileMenu;
import attendoff.Booking.BookStats;
import instructor.AttendanceOfficer;
import java.io.File;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;


public class ManageAttendance {
    private String atdOffID;
    List<Schedule> scheList ;
    List<Attendance> atdList ;
    public ManageAttendance(String atdOffID){
        this.atdOffID = atdOffID;
        scheList = Schedule.loadSchedule();
        atdList =  Attendance.loadAtd();
    }
    
    public ManageAttendance(){}
    
    // This one for generateing new Attendance
   
    public List<Schedule> dispNeedtoMarkSche(){
        List<Schedule> fs =new ArrayList<>();
        for(Schedule s : scheList){
            if(s.getStatus() != ScheStats.COMPLETED){
                continue;
            }
            
            if(!isAtdExist(s.getID(), atdList)){
                fs.add(s);
            }
        }
        
        return fs;
    }
    
    //past schedule means it has been marked
    public List<Schedule> dispMarkedSche(){
        List<Schedule> ps = new ArrayList<>();
        for(Schedule s : scheList){
            //if(!s.getClassID().getID().equals(classID)){
            //    continue;
            //}

            if(isAtdExist(s.getID(),atdList)){
                ps.add(s);
            }
        }
                
        return ps;
    }
    
    public List<Schedule> searchSchedule(String key, String cat){
        
         List<Schedule> filtered = new ArrayList<>();

            if(key.isEmpty()){
                return filtered;
            }

            for(Schedule a : Schedule.loadSchedule()){
                String x = "";
                switch(cat){
                    case "Instructor" -> x = a.getClassID().getInstructor().getName();
                    case "Discipline" -> x = a.getClassID().getDiscipline();
                    case "Grade" -> x = a.getClassID().getGrade();
                    case "Status" -> x = a.getStatus().toString();
                }

                if (x.trim().toLowerCase().contains(key.trim().toLowerCase())){
                    filtered.add(a);
                }
            }
            return filtered;
    }
    
        public List<Schedule> filterDate(List<Schedule> list, LocalDate sd){
            List<Schedule> filtered = new ArrayList<>();

            for(Schedule a : list){

                if(!a.getDate().isEqual(sd)){
                    filtered.add(a);
                }
            }
            return filtered;
        }
    
    //This must be perform in JToggleButton present,late, and absent (Put them in a groupButton)... can also be used to both update and add the attendance
    //or perhaps.. this att is already updaeted one...
    // IT WORKSS KYHHHH
    public boolean markAttendance(Attendance att){
        String dateTime = att.getDateTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")); //put it inside the markAtd.
        boolean f = false;
        
        List<String[]> updated = new ArrayList<>();
        
        for(Attendance a: atdList){
            if(a.getSchedule().getID().equals(att.getSchedule().getID()) &&
               a.getStudent().getId().equals(att.getStudent().getId())){
                
                String[] x = {att.getSchedule().getID(), att.getStudent().getId(),
                            att.getStatus().toString(), dateTime, att.getAtdOff().getId()};
                
                updated.add(x);
                f = true;
            } else{
                String[] x = {a.getSchedule().getID(), a.getStudent().getId(),
                        a.getStatus().toString(), a.getDateTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")),
                        a.getAtdOff().getId()};
                updated.add(x);
            }
        }
        
        if(f){
            for(String[] u :updated){
                
                CRUD.updateRecord(AttendanceOfficer.ROLE, new File(FileMenu.ATTENDANCE), u);
            }
        }
        return f;
    }
    
    //will add each =
    public boolean generateAtd(String scheID){
        
        List<String[]> atds = new ArrayList<>();
        
        
        for(Booking b : Booking.loadBooking()){
            if(b.getStatus() !=BookStats.COMPLETED){
                continue;
            }
            
            for(Schedule s: scheList){
                if(!scheID.equals(s.getID())){
                    continue;
                }
                
                //cross check in case it has existed before.. just a guard..
                if(isAtdExist(s.getID(), atdList)){
                    return false;
                }
                
                if(s.getClassID().getID().equals(b.getClassID().getID())){
                    
                    //uhh I think better to use string cuz I only wanna add the value...
                    String[] x = {s.getID(), b.getStudent().getId(), AttendStats.ABSENT.toString(),
                        LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")), atdOffID };
                    atds.add(x);
                }
            }
        }
        
        if(!atds.isEmpty()){
            
            for(String[] a: atds){
        
                CRUD.addRecord(AttendanceOfficer.ROLE, new File(FileMenu.ATTENDANCE), a);
        
            }
        
            return true;
        }
        
        return  false;
    }
    
    //attendance exist for that schedule
    public boolean isAtdExist(String scheID, List<Attendance> atdList){
        for(Attendance a: atdList){
            if(a.getSchedule().getID().equals(scheID)){
                return true;
            }
        }
        return false;
    }
}
