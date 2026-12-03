package General;

import static General.Room.MIN_CAPACITY;
import Util.CRUD;
import Util.FileMenu;
import Util.Time;
import java.io.File;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;


//Things to validate = room cap input didnt exceed the max cap of room 


public class Schedule{
    private final int classInterval = 15;
    private final int slotInterval = 5;
    private final LocalTime OPEN = LocalTime.of(14, 0); //academy starts open time
    private final LocalTime CLOSE = LocalTime.of(21, 0); // academy close time
    private final int MIN_DURATION = 45;
    private final int MAX_DURATION =150;
    
    //UPDATE THE CLASS AS WELL DONT FORGETTTTT.. 
    
    private String scheID;
    private LocalTime sTime;
    private LocalTime eTime;
    private LocalDate date;
    private ScheStats status;
    private MAClass classID;
    private Room room;
   
    public Schedule(){}
    
    public Schedule(String scheID, MAClass classID, LocalDate date, LocalTime sT, LocalTime eT, Room room, ScheStats status){
        this.scheID = scheID;
        this.classID = classID;
        this.date = date;
        this.sTime=sT;
        this.eTime =eT;
        this.room = room;
        this.status = status;
    }
    
    public String getID(){return scheID;}
    public MAClass getClassID(){return classID;}
    public Room getRoom(){return room;}    
    public LocalTime getStartTime(){
        return sTime;}
    public LocalTime getEndTime(){return eTime;}
    public LocalDate getDate(){return date;}
    //THIS ONE I'M STILL CONSIDERING...
    public ScheStats getStatus(){
        LocalDateTime dT = LocalDateTime.of(date, eTime);
        
        if(!dT.isAfter(LocalDateTime.now())){
            return ScheStats.COMPLETED;
        }
        
        return status;
    }
   
    
    
    public void setDuration(int duration){ //class duration, this wont be included.. mainly to set the duration in GUI.. later put it in classMA class 
        this.duration = duration;}
    public void setStartTime(LocalTime time){this.sTime = time;}
    public void setEndTime(LocalTime time){this.eTime = time;}
    public void setDate(LocalDate date){this.date = date;}
    //public ScheStats setStatus(){
        
    //}
    
    
    /*========================================================================================================================================
                            Hihi THIS IS FOR THE TIME THINGY HANDLING hihhihihi
    */
    
    //CREATE A VALIATION WHERE DURATION MUST BE SET FIRST BEFORE CHOOSING THE TIME..
    private boolean isFreeSlot(LocalDate sd, LocalDate ed, String instID, LocalTime s1, LocalTime e1){
        
        for(Schedule s : loadSchedule() ){
            if(!s.getClassID().getInstructor().getId().equals(instID)){
                continue;
            }
            
            if(!s.getDate().isBefore(sd) && !s.getDate().isAfter(ed)){
                continue;
            }
            
            if(Time.isOverlapTime(s1, e1, s.getStartTime(), s.getEndTime())){
                return false;
            }
        }
        return true;
    }

    //either use Schedule class or imediate date.... but the date must be string
    //CONSIDER: String date and instID, because if using Schedule object, I might need to set the value first
    //THis one is to obtain the free time slot for the instructor itself..
        private boolean isFreeSlot(LocalDate sd, LocalDate ed, String instID, LocalTime s1, LocalTime e1, List<Schedule> all){
        
        for(Schedule s : all ){
            if(!s.getClassID().getInstructor().getId().equals(instID)){
                continue;
            }

            
            if(!s.getDate().isBefore(sd) && !s.getDate().isAfter(ed)){
                continue;
            }
            
            if(isOverlapTime(s1, e1, s.getStartTime(), s.getEndTime())){
                return false;
            }
        }
        return true;
    }

    //either use Schedule class or imediate date.... but the date must be string
    //CONSIDER: String date and instID, because if using Schedule object, I might need to set the value first
    //THis one is to obtain the free time slot for the instructor itself..
    public List<String> dispFreeTimeSlot(LocalDate sd, LocalDate ed, String instID, int duration){
        List<String> timeSlot = new ArrayList<>();
        if (duration <= MIN_DURATION || duration >= MAX_DURATION) {
            return timeSlot;
        }
        //mutable
        LocalTime start = OPEN; 
        List<Schedule> scheList = loadSchedule();
        
        while(!start.plusMinutes(duration).isAfter(CLOSE)){
            
            
            LocalTime end = start.plusMinutes(duration);
            
            
            if(isFreeSlot(sd, ed, instID, start, end, scheList)){
                timeSlot.add(start+ "-"+ end);
            }
            
            start = start.plusMinutes(slotInterval);
            
        }
        
        return timeSlot;   
    }
        //Validation On dates
    //non clickable event for the GUI if false
    public boolean isFreeDate(LocalDate sd, LocalDate ed, String instID, int duration){
        return !dispFreeTimeSlot(sd,ed, instID, duration).isEmpty();
    }
    
    /*================================================================================================================================= 
                                                For Room handling
    */
    //also check valid Room for the class, to reduce the load
    public List<Room> validRoomCap(int cap, String type){
        List<Room> roomList = Room.loadRoom();
        
        List<Room> valid = new ArrayList<>();
        
        for(Room r : roomList){
            //recommend the room base on the room name.. so each discipline can only use their own dedicated room..
            if(!r.getName().toLowerCase().trim().contains(type.toLowerCase().trim())){
                continue;
            }
            //Or maybe I put a JPanel later..
            if(cap <= r.getCapacity() && cap >= MIN_CAPACITY){
                valid.add(r);
            }
        }
        
        return valid;
    }
    
    //this one is for displaying pruposes
    public List<String> scheAvailRoom(LocalDate sd, LocalDate ed, LocalTime sT, LocalTime eT, int cap, String type){
        //load all the room from the file
        List<Room> roomList = validRoomCap(cap, type);
        List<Schedule> scheList = loadSchedule();
        
        //string??? why room.. nvm I need the ID
        List<String> avail = new ArrayList<>();
        
        
        if(roomList.isEmpty()){
            System.out.println("no");
            return avail;
        }
        
        System.out.println("got");
        for(Room r: roomList){
            System.out.println("load the room");
            boolean f = true;
            for(Schedule s : scheList){
                
                if(!r.getID().equals(s.getRoom().getID())){
                    continue;
                }
                
                //between 2 dates.. so if the instructor wanna create new class, the room will be checked that it is available for each recurring schedule;
                //can also for reschedule.. 'ed' will be set the same as 'sd'...
                //if it's not within the range dont need to check it's overlapping or not...
                if(s.getDate().isBefore(sd) || s.getDate().isAfter(ed)){
                    continue;
                }
                //returns false if it's overlaps
                if(!Time.isOverlapTime(s.getStartTime(), s.getEndTime(), sT, eT)){
                    f=false;
                    break;
                }
            }
            
            if(f){
                avail.add(r.getName() + " - " + r.getID());
            }
        }
        //later check if the avail room empty or not..
        return avail;
    }
    
        
    public boolean isConlfict(LocalDate date, LocalTime sT, LocalTime eT, String roomID){
        List<Schedule> scheList = loadSchedule();
        
        for(Schedule s:scheList ){
            if(!s.getDate().equals(date)){
                continue;
            }
            if(!Time.isOverlapTime(s.getStartTime(), s.getEndTime(), sT, eT)){
                continue;
            }
            //there is a conflicting schedule..
            if(s.getRoom().getID().equals(roomID)){
                return true;
            }
        }
        
        return false;
    }
    
    
    /*======
                  FILE HANDLING \
    =====================*/
    
    public static List<Schedule> loadSchedule(){
        File file = new File(FileMenu.SCHEDULE);
        List<String[]> read = CRUD.readFile(file);
        read.remove(0);
        List<Schedule> output = new ArrayList<>();

        try{
            for(String[] r : read){
            
//output.add(new Schedule(r[0], classRep.findID(r[1]), LocalDate.parse(r[2]), LocalTime.parse(r[3]), LocalTime.parse(r[4]),
            //Room.findID(r[5]), ScheStats.valueOf(r[6])));
                output.add(new Schedule(r[0], MAClass.findClass(r[1]), LocalDate.parse(r[2]), LocalTime.parse(r[3]), LocalTime.parse(r[4]),
                Room.findRoom(r[5]), ScheStats.valueOf(r[6])));
            
            }
        }  catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Array Index Out Of Bound occurs, schedule");
        } catch(DateTimeParseException e){
            System.out.println("Invalid parsing the time format, schedule");
        } catch (NullPointerException e){
            System.out.println("There is Null value, schedule");
        } catch (IllegalArgumentException e){
            System.out.println("Illegal Argument Excpeiton, schedulex"); //for my enum the schestats one
        }
        return output;
    }
   
    
    
    public static Schedule findSchedule(String id){
        for(Schedule v: loadSchedule()){
            if(v.getID().equals(id)){
                return v; //returns a student information FULL 
            }
        }
        
        return new Schedule();
    }
    /*
    @Override
    public boolean overwrite(Schedule sche){
        List<Schedule> old = loadSchedule();
        boolean f = false;
        
        String header = "scheID | classID | className | desc | discipline | level | maxStudent | date | timeStart | timeEnd | roomID";
        List<Schedule> updated = new ArrayList<>();
        
        for(Schedule s : old){
            if(s.getID().equals(sche.getID())){
                if(s.equals(sche)){
                    return false; //this is if it has same content, it's no use of opverwritting it, but if u overwrite it it's not a biggie either
                }
                updated.add(sche);
                f = true;
            } else{
                updated.add(s);
            }
        }
        
        if(!f){
            //this is if the file that need to be overwritten is not found, to know whether the overwrite succesful or not
            return false;
        }
        return overWriteFile(updated, SCHEDULE, header);
    }
    */
    
    //sorting all schedules from the earliest schedule to the latest..
    public static void sortScheDateTime(List<Schedule> l) {
        l.sort(Comparator.comparing(Schedule::getDate).thenComparing(Schedule::getStartTime));
    }
    
 
}
