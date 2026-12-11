/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package system.attendance_office;

import system.instructor.MAClass;
import system.util.*;
import system.structure.StudentAccount;
import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import system.instructor.Schedule;

public class Booking {
    private String bookingID;
    private String student;
    private String classID;
    private LocalDate bookingDate;
    private LocalDate scheduledDate;
    private String status;
    private String scheID;
    
    public Booking(){}
    
    // Constructor
    public Booking(String bookingID, String student, String classID, String scheID, LocalDate bookingDate, LocalDate scheduledDate, String status) {
        this.bookingID = bookingID;
        this.scheID = scheID;
        this.student = student;
        this.classID = classID;
        this.bookingDate = bookingDate;
        this.scheduledDate = scheduledDate;
        this.status = status;
    }

    // Getters
    public String getBookingID(){return bookingID;}

    public String getStudent(){return student;}
    public String getClassID(){return classID;}
    public LocalDate getBookingDate(){return bookingDate;}
    public String getScheID(){return scheID;}
    public LocalDate getScheduledDate(){return scheduledDate;}

    public String getStatus(){return status;}
    
    public static List<Booking> loadBooking(){
          File file = new File("data",FileMenu.BOOKING);
        List<String[]> read = CRUD.readFile(file);
        read.remove(0);
        
        List<Booking> bookings = new ArrayList<>();

        try {
            for (String[] b : read) {
                bookings.add(new Booking(b[0],b[1],b[2],b[3],
                    LocalDate.parse(b[4]),LocalDate.parse(b[5]),b[6]));
            }

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Booking Array Index Out Of Bound occurs");

        } catch (DateTimeParseException e) {
            System.out.println("Invalid parsing the date format, booking");

        } catch (NullPointerException e) {
            System.out.println("There is Null value, booking");

        } catch (IllegalArgumentException e) {
            System.out.println("Illegal Argument Exception, booking");
        }

        return bookings;
    }

}