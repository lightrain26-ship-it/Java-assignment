/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package attendoff;

import General.MAClass;
import Util.CRUD;
import Util.FileMenu;
import instructor.Repository;
import instructor.Student;
import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class Booking {
    public enum BookStats{
        COMPLETED,
        CONFIRMED
    }
    
    private String bookingID;
    private Student student;
    private MAClass classID;
    private LocalDate bookingDate;
    private LocalDate scheduledDate;
    private BookStats status;
    
    public Booking(){}
    
    // Constructor
    public Booking(String bookingID, Student student, MAClass classID,
                   LocalDate bookingDate, LocalDate scheduledDate,
                   BookStats status) {

        this.bookingID = bookingID;
        this.student = student;
        this.classID = classID;
        this.bookingDate = bookingDate;
        this.scheduledDate = scheduledDate;
        this.status = status;
    }

    // Getters
    public String getBookingID() {
        return bookingID;
    }

    public Student getStudent() {
        return student;
    }

    public MAClass getClassID() {
        return classID;
    }

    public LocalDate getBookingDate() {
        return bookingDate;
    }

    public LocalDate getScheduledDate() {
        return scheduledDate;
    }

    public BookStats getStatus() {
        return status;
    }
    
    public static List<Booking> loadBooking(){
          File file = new File(FileMenu.BOOKING);
        List<String[]> read = CRUD.readFile(file);
        read.remove(0);
        
        List<Booking> bookings = new ArrayList<>();

        try {
            for (String[] b : read) {
                bookings.add(new Booking(
                    b[0],
                    Student.findStudent(b[1]),
                    MAClass.findClass(b[2]),
                    LocalDate.parse(b[3]),
                    LocalDate.parse(b[4]),
                    BookStats.valueOf(b[5].toUpperCase())
                ));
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

    
    public static Booking findID(String id) {
        for (Booking b : Booking.loadBooking()) {
            if (b.getBookingID().equals(id)) {
                return b;
            }
        }

        return new Booking();
    }
}
