package system.structure;

import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

import system.util.CRUD;
import system.util.FileMenu;

public class UserLoad extends User {

    public UserLoad(String userID, String password, String name,String email,String phone, LocalDate dob,String gender, LocalDate dateJoined ){
        super(userID, password, name, email, phone, dob, gender, dateJoined);
    }
    public UserLoad(){};

    @Override 
    public String[] toFileRow(){
        return new String[]{getId(), getPassword(),getRole(), getName(), getEmail(), getPhone(), getDob().toString(), getGender(), getDateJoined().toString()};
    }
    @Override 
    public String getRole() {
        return null;
    }
    public static List<AdminAccount> loadAdmin() throws IllegalArgumentException{
        
        File file = new File("data",FileMenu.ADMIN); 
        List<String[]> read = CRUD.readFile(file); 
        read.remove(0);
        List<AdminAccount> vals = new ArrayList<>(); 
        try{
            for (String[] s : read) {
            // deactivated (N/A) or broken row: skip it and go to the next row
            if (s.length < 9 || s[1].equalsIgnoreCase(FileMenu.EMPTY_DOMAIN)) {
            continue;
               }
            try {
              vals.add(AdminAccount.fromRow(s));
            } catch (DateTimeParseException e) {
        // one bad date only skips this row, not the rest
          System.out.println("Skipped bad admin row: " + s[0]);
          }
         }       
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Array Index Out Of Bound occurs, Adminstrator");
        } catch(DateTimeParseException e){
            System.out.println("Invalid parsing the time format, Administrator");
        } catch (NullPointerException e){
            System.out.println("There is Null value, Administrator");
        }
        
        return vals;
    }

    public static List<StaffAccount> loadManager() throws IllegalArgumentException{
        
        File file = new File("data",FileMenu.MANAGER); 
        List<String[]> read = CRUD.readFile(file); 
        read.remove(0);
        List<StaffAccount> vals = new ArrayList<>(); 
        try{
            for (String[] s : read) {
            // deactivated (N/A) or broken row: skip it and go to the next row
           if (s.length < 9 || s[1].equalsIgnoreCase(FileMenu.EMPTY_DOMAIN)) {
             continue;
          }
           try {
             vals.add(StaffAccount.fromRow(s));
             } catch (DateTimeParseException e) {
             // one bad date only skips this row, not the rest
             System.out.println("Skipped bad manager row: " + s[0]);
              }
          }        
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Array Index Out Of Bound occurs, Manager");
        } catch(DateTimeParseException e){
            System.out.println("Invalid parsing the time format, Manager");
        } catch (NullPointerException e){
            System.out.println("There is Null value, Manager");
        }
        
        return vals;
    }

}
