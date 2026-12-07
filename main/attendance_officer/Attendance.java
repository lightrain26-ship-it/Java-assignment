package attendoff;
import General.Schedule;
import Util.CRUD;
import Util.Date;
import Util.Time;
import instructor.AttendanceOfficer;
import instructor.Repository;
import instructor.Student;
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
    private Student student;
    private Schedule schedule;
    private AttendanceOfficer atdOff;
    
    public static final String ATTENDANCE = "src/instructor/attendance.txt";

    //better use this one cuz I can immedietaley called the stuent name
    public Attendance(Schedule scheid, Student studid, AttendStats status, LocalDateTime dateTime, AttendanceOfficer atdOff){
        this.student = studid;
        this.stats = status;
        this.schedule = scheid;
        this.dateTime = dateTime;
        this.atdOff = atdOff;
    }
    
    public Attendance(){
        
    }
    
    //accessor (getter)
    public Student getStudent(){return student;}
    public Schedule getSchedule(){return schedule;}
    public AttendStats getStatus(){return stats;    }
    public LocalDateTime getDateTime(){        return dateTime;    }
    public AttendanceOfficer getAtdOff(){return atdOff;}
    
    //mutator(setter)
    public void setStatus(AttendStats stats){        this.stats = stats;    }
    public void setDateTime(String date){        this.dateTime= LocalDateTime.parse(date);}
    //;ater just use the findID..
    public void setAtdOff(AttendanceOfficer id){this.atdOff = id;}
    

           
    
    public static List<Attendance> loadAtd(){
        File file = new File(ATTENDANCE);
        List<String[]> read = CRUD.readFile(file);
        read.remove(0);
        
        List<Attendance> atds = new ArrayList<>();
        
        try{
            for(String[] a : read){
                AttendStats status = AttendStats.valueOf(a[2]);
                LocalDateTime dT = LocalDateTime.parse(a[3], DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

                //schedule and student will return in
                atds.add(new Attendance(Schedule.findSchedule(a[0]), Student.findStudent(a[1]), status, dT, AttendanceOfficer.findAO(a[4])));
            }
        } catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Array Index Out Of Bound occurs");
        } catch(DateTimeParseException e){
            System.out.println("Invalid parsing the time format");
        } catch (NullPointerException e){
            System.out.println("There is Null value");
        } catch (IllegalArgumentException e){
            System.out.println("Illegal Argument Excpeiton"); //for my enum
        }
        return atds;
    }
    
    //1 SCHEDULE WITH MANY STUDENTS
    public static List<Attendance> getScheduleAttendance(List<Attendance> all, String scheID){
        List<Attendance> atds = new ArrayList<>();  
        
        for(Attendance a : all){
            if(a.getSchedule().getID().equals(scheID)){
                atds.add(a);
                
            }
        }
        try{
        //lambda expression
        atds.sort(Comparator.comparing(attendance -> attendance.getStudent().getName()));
        } catch (NullPointerException e) {
            System.out.println("Cannot sort because student is null");
        }
        return atds;
    }
    
    //returns one STUDENT with MANY SCHEDULES
    public static List<Attendance> getStudentAttendance(List<Attendance> all, String studentID){
        
        List<Attendance> stuAtt = new ArrayList<>();
        
        for(Attendance a : all){
            if(a.getStudent().getId().equals(studentID)){
                stuAtt.add(a);
                System.out.println(a.getSchedule().getClassID().getClassName());
            }
        }
        
        return stuAtt;
    }
    
    
    
}
