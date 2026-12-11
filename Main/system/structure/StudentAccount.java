package system.structure;

import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

import system.util.CRUD;
import system.util.FileMenu;

public class StudentAccount extends User{
    private String specialty;
    private String grade;
    
    public StudentAccount(String id, String password, String name, String email, String phone, LocalDate dob, String gender, String specialty, String grade, LocalDate dateJoined) {
        super(id, password, name, email, phone, dob, gender, dateJoined);
        this.specialty = specialty;
        this.grade = grade;
    }

        //no information, since it has been deleted already :(
    public StudentAccount(String id, String name){
        super(id, null,name, null,null,null,null,null);
    }
    
    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    @Override
    public String getRole() {
        return "Student";
    }

    //Student.txt has 10 columns and no role column
    @Override
    public String[] toFileRow() {
        return new String[] {getId(), getPassword(), getName(), getEmail(), getPhone(), getDob().toString(), getGender(), specialty, grade, getDateJoined().toString()};
    }

    //One row for the table (password is never shown). Student has no role column
    public String[] toTableRow() {
        return new String[]{getId(), getName(), getEmail(), getPhone(), getDob().toString(),
                getGender(), specialty, grade, getDateJoined().toString()};
    }

    public static StudentAccount fromRow(String[] row) {
        return new StudentAccount(row[0], row[1], row[2], row[3], row[4],
                                LocalDate.parse(row[5]), row[6], row[7], row[8], LocalDate.parse(row[9]));
    }

    //Search every field except password
    public boolean matches(String keyword) {
        keyword = keyword.toLowerCase();
        return getId().toLowerCase().contains(keyword) 
            || getName().toLowerCase().contains(keyword)
            || getEmail().toLowerCase().contains(keyword)
            || getPhone().contains(keyword)
            || getDob().toString().contains(keyword)
            || getGender().equalsIgnoreCase(keyword)
            || specialty.toLowerCase().contains(keyword)
            || grade.toLowerCase().contains(keyword)
            || getDateJoined().toString().contains(keyword);
    }

    @Override
    public String toString() {
        return getId() + " | " + getName() + " | " + getEmail() + " | " + getPhone() + " | " + 
            getDob() + " | " + getGender() + " | " + specialty + " | " + grade + " | " + getDateJoined();
    }

    public static List<StudentAccount> loadStudent(){
        File file = new File("data",FileMenu.STUDENT); // can perhaps remove this and change it through fileRead
        List<String[]> read = CRUD.readFile(file); //change the var in File reader to String
        read.remove(0);
        List<StudentAccount> students = new ArrayList<>(); //create a new list consist of List of Object 'Student'
        
        try{
            for(String[] s : read){
                students.add(new StudentAccount(s[0],s[1],s[2],s[3],s[4],LocalDate.parse(s[5]),s[6],s[7],s[8], LocalDate.parse(s[9])));//just immediately add student cuz it doesnt contain other  "OBJECT" like Attendance
            }
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Array Index Out Of Bound occurs, Student");
        } catch(DateTimeParseException e){
            System.out.println("Invalid parsing the time format, Student");
        } catch (NullPointerException e){
            System.out.println("There is Null value, Student");
        }
        
        return students;
    }
    //??
    public static StudentAccount findStudent(String ID){
        for(StudentAccount s: loadStudent()){
            if(s.getId().equals(ID)){
                return s; //returns a student information FULL 
            }
        }
        
        LogRecord lr = LogRecord.findDeleted(ID);
        return new StudentAccount(lr.getAccountID(), lr.getAccountName());
    }
}
