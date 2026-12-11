
package system.instructor;


import system.util.*;
import java.io.File;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ASUS
 */
public class ManageSchedules{
    private static final String SCHEDULE_PREFIX = "SCH";
    private static final String ROLE = "Instructors";
    
    
    
    private String instID;
    private Schedule sche;
    
    public ManageSchedules(String instID){
        this.instID = instID;
    }
    

    public ManageSchedules(Schedule sche){
        this.sche = sche;
    }
   
    // pass on the new class that being created..
    public ScheError createClass(MAClass mc,int weeks){
        
        if(mc == null){
            return ScheError.MISSING;
        }
        //since the End Date has been determined by the system itself, so it will not cause any abnormlaity
        //whereas the startDate doesn't have any predefined method, so it's prone to abnormality
        if(!isFuture(mc.getStartDate())){
            return ScheError.PAST_SCHE;
        }
        
        
        String x[] = {mc.getID(), mc.getInstructor().getId(), mc.getDiscipline(),mc.getClassName(),mc.getGrade(), Integer.toString(mc.getMaxStudent()),
            mc.getRoom().getID(), mc.getStartDate().toString(), mc.getEndDate().toString(), mc.getStartTime().toString(), mc.getEndTime().toString(),
            mc.getStatus().toString(), Double.toString(mc.getPrice())
        };
        
        CRUD.addRecord(ROLE, new File("data", FileMenu.CLASS), x);
        
       if(generateSchedule(mc, weeks)){
           return ScheError.SUCCESS;
       }
       
       return ScheError.FAILED;
    }
    
    //no need to generate individual schedule right..?
    private boolean generateSchedule(MAClass mc, int weeks){
        List<String[]> schedules = new ArrayList<>();
        String scheID = IDGenerator.generateNextID(new File("data", FileMenu.SCHEDULE), "SCH");
        
        int nextNum = Integer.parseInt(scheID.substring(3));
        
        for(LocalDate d = mc.getStartDate(); weeks > 0; d = d.plusDays(7)){
            String x[] = {IDGenerator.fillNum(nextNum, SCHEDULE_PREFIX, 3), 
                        mc.getID(), d.toString(), mc.getStartTime().toString(), mc.getEndTime().toString(),
                        mc.getRoom().getID(), ScheStats.SCHEDULED.toString()};
            
            schedules.add(x);
            
            nextNum++;
            weeks--; //the duration of the class. how many time it will loops..
        }
        
        if(!schedules.isEmpty()){
            for(String[] s : schedules){
                CRUD.addRecord(ROLE, new File("data",FileMenu.SCHEDULE), s);
                
            }
            return true;
        }
        //if it fails or empty the schedules..
        return false;
    }
    
    
    //for getting all classes by instructor
    //get the id from this class itself
    public List<MAClass> viewInstClasses() {
        List<MAClass> ic = new ArrayList<>();
        List<MAClass> classList = MAClass.loadClass();
        
        for(MAClass m : classList) {
            if (!m.getInstructor().getId().equals(instID)) {
                continue;
            }
            //get all classes based on instid, later during display, make a distinction between active and inactive..
            ic.add(m);
        }
        return ic;
    }

    //disp list of schedules for 1 class and sort it from the earliest to the current date
    public List<Schedule> viewSchedules(String classID) {
        List<Schedule> schedules = new ArrayList<>();
        List<Schedule> scheList = Schedule.loadSchedule();
        
        for (Schedule s : scheList) {
            if (!s.getClassID().getID().equals(classID)) {
                continue;        
            }
            schedules.add(s);
        }
        
        Schedule.sortScheDateTime(schedules);
        return schedules;
    }
    
    
    public List<MAClass> searchClass(String cat, String key){
        
        List<MAClass> search = new ArrayList<>();
        
        for(MAClass m : viewInstClasses()){
            String x = "";
            switch(cat){
                case "Class" -> x = m.getClassName(); 
                case"Grade"-> x = m.getGrade();
                
            }
            
            if(x.trim().toLowerCase().contains(key.toLowerCase().trim())){
                search.add(m);
            }
        }
        
        return search;
    }
    
    //becuase from the input usually can only receive 1 value at a time or MAYBE I CAN CREATE NEW SCHEDULE THERE...
    //The instructorID parameter is the instructor that wanna edit the schedule
    //return an enum to know which error actually occurs.. if no error umm.. return no error :D
    public ScheError editSchedule(){
        //the schedule id will remain the same actually.. no need to give new idz
        //check whether it fulfill the requirement or not, in case there is a null or something perhaps...
        if(sche == null){
            return ScheError.MISSING;
        }
        if(!isFuture(sche.getDate())){ //ensure that the schedule that will be edited is the future class..
            return ScheError.PAST_SCHE;
        }
        if(sche.getStatus() == ScheStats.CANCELLED){
            return ScheError.CANCELLED_CLASS;
        }
        
        boolean found = false;
        
        //String[] header = {"scheID", "classID", "date", "startTime", "endTime", "roomID", "status"};
        
        List<String[]> updated = new ArrayList<>();
        //updated.add(header);
        
        
        for(Schedule s : Schedule.loadSchedule()){
            if(s.getID().equals(sche.getID())){
                String[] x = {sche.getID(), sche.getClassID().getID(), sche.getDate().toString(),
                    sche.getStartTime().toString(), sche.getEndTime().toString(), 
                    sche.getRoom().getID(), ScheStats.RESCHEDULED.toString()};
                
                updated.add(x);
                
                found = true;
            } else{
                //old schedule, untouched
                String[] x = {s.getID(), s.getClassID().getID(), s.getDate().toString(),
                    s.getStartTime().toString(), s.getEndTime().toString(), 
                    s.getRoom().getID(), s.getStatus().toString()};
                updated.add(x);
            }
        }
        
        if(found){
            for(String[] u :updated){
                CRUD.updateRecord(ROLE, new File("data",FileMenu.SCHEDULE), u);
            }
            return ScheError.SUCCESS;
        }
        
        return ScheError.MISSING;
    }
    
    public ScheError cancelSchedule(Schedule sche){
        
        if(sche == null){
            return ScheError.MISSING;
        }
        if(!isFuture(sche.getDate())){ //ensure that the schedule that will be edited is the future class..
            return ScheError.PAST_SCHE;
        }
        if(sche.getStatus() == ScheStats.CANCELLED){
            return ScheError.CANCELLED_CLASS;
        }
        
        boolean found = false;
        
        //String[] header = {"scheID", "classID", "date", "startTime", "endTime", "roomID", "status"};
        
        List<String[]> updated = new ArrayList<>();
        //updated.add(header);
        List<Schedule> sc = Schedule.loadSchedule();
        // only changeing the status
        for(Schedule s : sc){
            if(s.getID().equals(sche.getID())){
                String[] x = {sche.getID(), sche.getClassID().getID(), sche.getDate().toString(),
                    sche.getStartTime().toString(), sche.getEndTime().toString(), 
                    sche.getRoom().getID(), ScheStats.CANCELLED.toString()};
                
                updated.add(x);
                
                found = true;
            } else{
                String[] x = {s.getID(), s.getClassID().getID(), s.getDate().toString(),
                    s.getStartTime().toString(), s.getEndTime().toString(), 
                    s.getRoom().getID(), s.getStatus().toString()};
                updated.add(x);
            }
        }
        
        if(found){
            for(String[] u :updated){
                CRUD.updateRecord(ROLE, new File("data", FileMenu.SCHEDULE), u);
            }
            return ScheError.SUCCESS;
        }
        
        return ScheError.MISSING;
    }
    
    public boolean isFuture(LocalDate date){
        return Schedule.DATENOW.isBefore(date);
    }
    public ScheError completeSchedule(Schedule sche) {
        if(sche == null){
            return ScheError.MISSING;
        }
        if(!isFuture(sche.getDate())){ //ensure that the schedule that will be edited is the future class..
            return ScheError.PAST_SCHE;
        }
        if(sche.getStatus() == ScheStats.CANCELLED){
            return ScheError.CANCELLED_CLASS;
        }
        
        boolean found = false;
        
        List<String[]> updated = new ArrayList<>();
        //updated.add(header);
        List<Schedule> sc = Schedule.loadSchedule();
        // only changeing the status
        for(Schedule s : sc){
            if(s.getID().equals(sche.getID())){
                String[] x = {sche.getID(), sche.getClassID().getID(), sche.getDate().toString(),
                    sche.getStartTime().toString(), sche.getEndTime().toString(), 
                    sche.getRoom().getID(), ScheStats.COMPLETED.toString()};
                
                updated.add(x);
                
                found = true;
            } else{
                String[] x = {s.getID(), s.getClassID().getID(), s.getDate().toString(),
                    s.getStartTime().toString(), s.getEndTime().toString(), 
                    s.getRoom().getID(), s.getStatus().toString()};
                updated.add(x);
            }
        }
        
        if(found){
            for(String[] u :updated){
                CRUD.updateRecord(ROLE, new File("data", FileMenu.SCHEDULE), u);
            }
            return ScheError.SUCCESS;
        }
        
        return ScheError.MISSING;
    }
    
}
