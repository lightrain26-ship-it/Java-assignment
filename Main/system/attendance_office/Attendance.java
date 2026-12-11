package system.attendance_office;

import system.instructor.Schedule;
import system.util.*;
import system.structure.AttendanceOfficer;
import system.structure.StudentAccount;
import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;


public class Attendance{
    private AttendStats stats;
    private LocalDateTime dateTime;
    private StudentAccount student;
    private Schedule schedule;
    private AttendanceOfficer atdOff;
    

    //better use this one cuz I can immedietaley called the stuent name
    public Attendance(Schedule scheid, StudentAccount studid, AttendStats status, LocalDateTime dateTime, AttendanceOfficer atdOff){
        this.student = studid;
        this.stats = status;
        this.schedule = scheid;
        this.dateTime = dateTime;
        this.atdOff = atdOff;
    }
    
    public Attendance(){
        
    }
    
    //accessor (getter)
    public StudentAccount getStudent(){return student;}
    public Schedule getSchedule(){return schedule;}
    public AttendStats getStatus(){return stats;    }
    public LocalDateTime getDateTime(){        return dateTime;    }
    public AttendanceOfficer getAtdOff(){return atdOff;}
           
    
    public static List<Attendance> loadAtd(){
        File file = new File("data",FileMenu.ATTENDANCE);
        List<String[]> read = CRUD.readFile(file);
        read.remove(0);
        
        List<Attendance> atds = new ArrayList<>();
        
        try{
            for(String[] a : read){
                AttendStats status = AttendStats.valueOf(a[2]);
                LocalDateTime dT = LocalDateTime.parse(a[3], DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

                //schedule and student will return in
                atds.add(new Attendance(Schedule.findSchedule(a[0]), StudentAccount.findStudent(a[1]), status, dT, AttendanceOfficer.findAO(a[4])));
            }
        } catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Array Index Out Of Bound occurs, attendance");
        } catch(DateTimeParseException e){
            System.out.println("Invalid parsing the time format, attendance");
        } catch (NullPointerException e){
            System.out.println("There is Null value");
        } catch (IllegalArgumentException e){
            System.out.println("Illegal Argument Excpeiton, attendance"); //for my enum
        }
        return atds;
    }
    
//1 SCHEDULE WITH MANY STUDENTS
    public static List<Attendance> getScheduleAttendance(List<Attendance> all, String scheID){
        List<Attendance> atds = new ArrayList<>();  
        List<String> dup = new ArrayList<>();
        List<String> real = new ArrayList<>();
        
        for(Attendance a : all){
            if(!a.getSchedule().getID().equals(scheID)){
                continue;
            }
            if(real.contains(a.getStudent().getId())){
                dup.add(a.getStudent().getId());
                continue;
            }
            atds.add(a);
            real.add(a.getStudent().getId());
            
        }
        if(!dup.isEmpty()){
            for(String s : dup){
                System.out.println("Duplicate: " + s);
            }
            System.out.println("Total :" + dup.size());
        }
        
        //lambda expression
        try{
        atds.sort(Comparator.comparing(attendance -> attendance.getStudent().getName()));
        }catch (NullPointerException e){
            System.out.println("Student is null cannot retrieve it and unable to sort");
        }
        
        return atds;
    }
    
    //returns one STUDENT with MANY SCHEDULES
    public static List<Attendance> getStudentAttendance(List<Attendance> all, String studentID){
        List<String> dup = new ArrayList<>(); // if there is a duplicate exist in real.. it will be added here
        List<Attendance> stuAtt = new ArrayList<>();
        List<String> real = new ArrayList<>(); //THIS one is for the real value wihtout duplicate
        
        for(Attendance a : all){
            if(!a.getStudent().getId().equals(studentID)){
                continue;
            }
            if(real.contains(a.getSchedule().getID())){
                
                dup.add(a.getSchedule().getID());
                continue;
            }
            real.add(a.getSchedule().getID());
            stuAtt.add(a);
        }
        if(!dup.isEmpty()){
            for(String s : dup){
                System.out.println("Duplicate: " + s);
            }
            System.out.println("Total :" + dup.size());
        }
        return stuAtt;
    }
    
    
    
    
}
