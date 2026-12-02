package attendoff;

import instructor.Student;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;


public class StudAtdReport {
    


    Student student;
    private int present = 0;
    private int absent =0;
    private int late = 0;



    public StudAtdReport(Student student){
        this.student = student;
    }
    //this ocnstructor is need to reduce the time to obtain the attendances..
    // So instead of reread all the file all again, I just read it once and load it here..
    public StudAtdReport(int present, int absent, int late){
        this.present = present;
        this.absent = absent;
        this.late = late;


    }

    //=========================     GETTERS         =================================================================

    public int getPresent(){
        return present;
    }
    public int getAbsent(){return absent;}
    public int getLate(){return late;}


    // ==================       LOGIC           ===================================================================

    // Display Purposes... This one suppose to be inside the CLASS SCHEDULE OI
    public List<Attendance> StudentsInSession(String scheID){ //use Student sche because I might need to display their ID and Name for GUI
        List<Attendance> attendances = Attendance.loadAtd();

        List<Attendance> atds = new ArrayList<>();
        for(Attendance a : attendances){
            //OIIII CHECK WITH THE OTHERS LATERR YAAA!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
            if(scheID.equals(a.getSchedule().getID())){
                atds.add(a); 
            }

        }
        //lambda expression


        return atds;
    }

    //calc student attendance status
    public StudAtdReport calcStudentAttendance(){
        
        
        for(Attendance s : Attendance.getStudentAttendance(Attendance.loadAtd(), student.getId())){ //this return 1 scheID with different students
            switch(s.getStatus()){
                case AttendStats.PRESENT -> present++;
                case AttendStats.ABSENT -> absent++;
                case AttendStats.LATE -> late++;
            }
        }
        
        
        return new StudAtdReport(present, absent,late);
    }
    
    //this one to display it to the stuent
    public double studentAttRate(){
        //PUT ON CONSIDERATION
        int totalSche = present+late+absent;
        int additionalAbsent = absent + late/3;
        
        // Okay,... just in case.. 
        // 3 lates will be converted to 1 absent. the 1 late will be turned to absent, while the other 2 late will be added as PRESENT.. I mean it's kinda logical..
        
        return ScheAtdReport.attRate(totalSche - additionalAbsent, totalSche);
    }


}
