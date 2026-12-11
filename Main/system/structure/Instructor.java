package system.structure;

import system.util.CRUD;
import system.util.FileMenu;

import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class Instructor extends User{
    private String role;
    private String speciality;
    private String grade;
    
    // private final static String INSTRUCTOR = "src/instructor/instructor.txt";
    
    public Instructor(String userID, String password, String name,String email,String phone, LocalDate dob,String gender, LocalDate dateJoined, String speciality, String grade,String role){
        super(userID, password, name,email,phone,dob,gender,dateJoined);
        this.speciality = speciality;
        this.grade = grade;
        this.role = role;
    }
    //no information, since it has been deleted already :(
    public Instructor(String id, String name){
        super(id, null,name, null,null,null,null,null);
    }
    
    public String getRole(){return role;}
    public String getSpeciality(){return speciality;}
    public String getGrade(){return grade;}
    
    //any setter method?

    public static List<Instructor> loadInst(){
        
        File file = new File("data",FileMenu.INSTRUCTOR); 
        List<String[]> read = CRUD.readFile(file); 
        read.remove(0);
        List<Instructor> instructors = new ArrayList<>(); 
        try{
            for(String[] s : read){
                instructors.add(new Instructor(s[0],s[1],s[3],s[4], s[5],LocalDate.parse(s[6]),s[7],LocalDate.parse(s[10]),s[8], s[9], s[2]));
            }
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Array Index Out Of Bound occurs, Student");
        } catch(DateTimeParseException e){
            System.out.println("Invalid parsing the time format, Student");
        } catch (NullPointerException e){
            System.out.println("There is Null value, Student");
        }
        
        return instructors;
    }

    public static Instructor findInst(String id) {
        for(Instructor l :loadInst()){
            if(l.getId().equals(id)){
                return l; //returns a student information FULL 
            }
        }
        LogRecord lr = LogRecord.findDeleted(id);
        return new Instructor(lr.getAccountID(), lr.getAccountName());
    }
    
    @Override
    public String[] toFileRow() {
        return new String[]{getId(), getPassword(), getRole(), getName(), getEmail(),
                getPhone(), getDob().toString(), getGender(), getDateJoined().toString()};
    }
    
    
}
