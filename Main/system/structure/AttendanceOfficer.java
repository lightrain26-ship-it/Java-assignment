package system.structure;


import system.util.CRUD;
import system.util.FileMenu;

import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class AttendanceOfficer extends User{
   private String role;

//    private final static String ATTOFFICER = "src/instructor/attendanceOfficer.txt";
    
    public AttendanceOfficer(String userID, String password, String name,String email,String phone, LocalDate dob,String gender, LocalDate dateJoined, String role){
        super(userID, password, name,email,phone,dob,gender,dateJoined);
        this.role = role;
    }
    //no information, since it has been deleted already :(
    public AttendanceOfficer(String id, String name){
        super(id, null,name, null,null,null,null,null);
    }
    
    
    
    
    
    public static List<AttendanceOfficer> loadAO() throws IllegalArgumentException{
        
        File file = new File("data", FileMenu.ATTENDANCEOFFICE); 
        List<String[]> read = CRUD.readFile(file); 
        read.remove(0);
        List<AttendanceOfficer> vals = new ArrayList<>(); 
        try{
            for(String[] s : read){
                vals.add(new AttendanceOfficer(s[0],s[1],s[3],s[4], s[5],LocalDate.parse(s[6]),s[7],LocalDate.parse(s[8]), s[2]));
            }        
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Array Index Out Of Bound occurs, Student");
        } catch(DateTimeParseException e){
            System.out.println("Invalid parsing the time format, Student");
        } catch (NullPointerException e){
            System.out.println("There is Null value, Student");
        }
        
        return vals;
    }
    
    
    public static AttendanceOfficer findAO(String id){
        
        for(AttendanceOfficer l :loadAO()){
            if(l.getId().equals(id)){
                return l; //returns a student information FULL 
            }
        }
        LogRecord lr = LogRecord.findDeleted(id);
        return new AttendanceOfficer(lr.getAccountID(), lr.getAccountName());
    }
        @Override
    public String getRole() {
        return role;
    }

    @Override
    public String[] toFileRow() {
        return new String[]{getId(), getPassword(), getRole(), getName(), getEmail(),
                getPhone(), getDob().toString(), getGender(), getDateJoined().toString()};
    }


}
