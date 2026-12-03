package General;

import Util.CRUD;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

// One row of room.txt (roomID | roomName | capacity) plus its equipment from Room_equipment.txt.
public class Room {
    public static final File FILE = new File("src/instructor/room.txt");
    public static final int MIN_CAPACITY = 5;
    
    private String roomID;
    private String roomName;
    private int capacity;
    

    public Room() { }
    
    public Room(String id, String name, int cap){
        this.roomID =id;
        this.roomName = name;
        this.capacity = cap;
    }
    
    public String getID(){return roomID;}
    public String getName(){return roomName;}
    public int getCapacity(){return capacity;}
    
    
    public static List<Room> loadRoom() {
        
        List<String[]> read = CRUD.readFile(FILE);
        read.remove(0);
        
        List<Room> output = new ArrayList<>();
        
        try{
            for(String[] r : read){
                
//output.add(new Schedule(r[0], classRep.findID(r[1]), LocalDate.parse(r[2]), LocalTime.parse(r[3]), LocalTime.parse(r[4]),
            //Room.findID(r[5]), ScheStats.valueOf(r[6])));
                output.add(new Room(r[0], r[1], Integer.parseInt(r[2])));
                
            }
        }  catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Array Index Out Of Bound occurs, Room");
        } catch (NullPointerException e){
            System.out.println("There is Null value, Room");
        }catch (RuntimeException e){
            System.out.println("Invalid parsing value.. Room");
        }
        
        return output;
    }

    // look in a list you already loaded (avoids re-reading the files)
    public static Room findRoom(String id) {
        for (Room r : Room.loadRoom()) {
            if (r.getID().equals(id)) {
                return r;
            }
        }
        return null;
    }
    

}