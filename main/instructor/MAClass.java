
package General;

import Util.CRUD;
import Util.FileMenu;
import attendoff.Booking;

import instructor.Instructor;
import java.io.File;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class MAClass {
    public static final String CLASS_PREFIX = "CLS";
    
    public enum ClassStats{
        ACTIVE,
        INACTIVE
    }
    
    private Instructor inst;
    
    
    private String classID;
    private String className;
    private String grade;
    private String discipline;
    private int maxStud;
    
    private LocalTime sTime;
    private LocalTime eTime;
    private LocalDate sDate;
    private LocalDate eDate;
    private Room room;
    private DayOfWeek dow;
    private double price;
    private ClassStats stat;

    public MAClass(){}

    public MAClass(String classID, Instructor inst, String discipline, String className, String grade, int maxStud, Room room, 
            LocalDate sDate, LocalDate eDate, LocalTime sTime, LocalTime eTime, ClassStats stat, double price) {
        this.classID = classID;
        this.inst = inst;
        this.discipline = discipline;
        this.className = className;
        this.grade = grade;
        this.maxStud = maxStud;
        this.room = room;
        this.sDate = sDate;
        this.eDate = eDate;
        this.eTime = eTime;
        //this.dow = dow;
        this.sTime = sTime;
        this.stat = stat;
        this.price = price;   
    }
    
    
    //accessor
    public String getID(){return classID;}
    public String getDiscipline(){return discipline;}
    public String getClassName(){return className;}
    public String getGrade(){return grade;}
    public int getMaxStudent(){return maxStud;}
    public Instructor getInstructor(){return inst;}
    public Room getRoom(){return room;}
    public LocalTime getStartTime(){ return sTime;}
    public LocalTime getEndTime(){ return eTime;}
    public LocalDate getStartDate(){return sDate;}
    public LocalDate getEndDate(){ return eDate;}
    public ClassStats getStatus(){return stat;}
    public double getPrice(){return price;}    
    //can be change (mutators)
    public void setMaxStudent(int maxStudent){this.maxStud = maxStudent;}
    public void setClassName (String name){this.className = name;    }
    public void setGrade (String grade){this.grade = grade;}
    //for creating a class base
    public void setInstructor (Instructor instructor){this.inst = instructor;}
    
    
    //this can be use mainly for set a limitaiton when it hits the max
    public int countStudent(){
        int count = 0;
        List<String> students = new ArrayList<>();
        
        for(Booking b : Booking.loadBooking()){
            if(!b.getStatus().equals("COMPLETED")) {
                continue;
            }
            
            if(!b.getClassID().getID().equals(classID)){ //
                continue;
            }
            // In case there's 2 student book and has paid for the class
            if(students.contains(b.getStudent().getId())){
                throw new IllegalArgumentException("There is a duplicate student booking the same class");
            }
            students.add(b.getStudent().getId());
            count++;
        }
        
        return count;
    }
    
    
    public static List<MAClass> loadClass(){
        File file = new File(FileMenu.CLASS);
        List<String[]> read = CRUD.readFile(file);
        read.remove(0);
        List<MAClass> classes = new ArrayList<>();
        try{
            for(String[] c : read){
                classes.add(new MAClass(c[0], Instructor.findInst(c[1]), c[2], c[3], c[4], Integer.parseInt(c[5]), Room.findRoom(c[6]), 
                        LocalDate.parse(c[7]), LocalDate.parse(c[8]), LocalTime.parse(c[9]), LocalTime.parse(c[10]), 
                        ClassStats.valueOf(c[11]), Double.parseDouble(c[12])));
            }
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Array Index Out Of Bound occurs, Class");
        } catch(DateTimeParseException e){
            System.out.println("Invalid parsing the time format, class");
        } catch (NullPointerException e){
            System.out.println("There is Null value, class");
        } catch (IllegalArgumentException e){
            System.out.println("Illegal Argument Excpeiton, class"); //for my enum the schestats one
        }
        return classes;
    }
    
    
    public static MAClass findClass( String id ){
        for(MAClass l :loadClass()){
            if(l.getID().equals(id)){
                return l; //returns a student information FULL 
            }
        }
        return new MAClass();
    
    }
    
    public int countSchedule(){
        int count = 0;
        for(Schedule s : Schedule.loadSchedule()){
            if(!s.getClassID().getID().equals(classID)){continue;}
            if(s.getStatus() == ScheStats.SCHEDULED || s.getStatus() == ScheStats.RESCHEDULED){
                count ++;
            }
        }
        return count;
    }
    

   
}
