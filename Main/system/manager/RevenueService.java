package system.manager;

import system.util.*;
import system.structure.PaymentLog;
import java.io.File;
import java.time.LocalDate;
import java.time.Year;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.HashMap;


public class RevenueService {
    private int skippedRows = 0;

    private List<PaymentLog> getPaymentsBetween(LocalDate from, LocalDate to){
        if (from.isAfter(to)){
            throw new IllegalArgumentException("Start must before end date.");
        }
        List<PaymentLog> result = new ArrayList<>();

        for (PaymentLog payment: getPayments()){
            LocalDate date = payment.getPaymentDate();
            if (!date.isBefore(from) && !date.isAfter(to)){
                result.add(payment);
            }
        }
        return result;
    }
//new code
    private Map<String, String> getBookingStatus(){
        File bookingFile = new File("data", FileMenu.BOOKING);
        List<String[]> rows = CRUD.readFile(bookingFile);
        Map<String, String> status = new HashMap<>(); 

        for(int k =1; k < rows.size(); k++){
            String[] row = rows.get(k);
            status.put(row[0], row[6]);
        }
        return status;
    }

    private boolean countAsRevenue(PaymentLog payment, Map<String, String> bookingstatus){
        if(payment.getStatus().equalsIgnoreCase("Paid") && !"Cancelled".equalsIgnoreCase(bookingstatus.get(payment.getBookingID()))){
            return true;
        } else {
            return false;
        }
    }


    public List<PaymentLog> getPayments(){
        File paymentFile = new File("data" , FileMenu.PAYMENT);
        List<String[]> rows = CRUD.readFile(paymentFile);
        skippedRows = 0;

        List<PaymentLog> payments = new ArrayList<>();
        for (int r = 1; r < rows.size(); r++) {                // skip header (row 0)
            String[] row = rows.get(r);
            try {
                payments.add(PaymentLog.fromRow(row));          // may fail on a bad row
            } catch (RuntimeException e) {
                skippedRows++;                                  // count it, then move on
            }
        }   
        return payments;
    }
    

    public int getSkippedRows(){
        return skippedRows;
         }

    public double getTotalRevenue(){
        return getTotalRevenue(LocalDate.MIN, LocalDate.MAX);
    }


    public double getTotalRevenue(LocalDate from, LocalDate to){
        double total = 0;
        Map<String, String> bookingStatus = getBookingStatus();
        for (PaymentLog payment : getPaymentsBetween(from, to)) {
            if (countAsRevenue(payment, bookingStatus)) {
                total += payment.getAmount();
            }
        }
        return total;
    }

    public Map<String, Integer> getBookingStatusCount(){
        return getBookingStatusCount(LocalDate.MIN, LocalDate.MAX);
    }

    public Map<String, Integer> getBookingStatusCount(LocalDate from, LocalDate to){
        Map<String, Integer> counts = new TreeMap<>();
        File bookingFile = new File("data", FileMenu.BOOKING);
        List<String[]> rows = CRUD.readFile(bookingFile);
        
        for(int k =1; k < rows.size(); k++){
            String[] row = rows.get(k);
            LocalDate date = LocalDate.parse(row[4]);
            if (!date.isBefore(from) && !date.isAfter(to)){
                String bookingStatus = row[6];
                counts.put(bookingStatus, counts.getOrDefault(bookingStatus, 0) + 1);
            }
        }
        return counts;
    }

    public Map<Year, Double> getRevenueByYear(){
        return getRevenueByYear(LocalDate.MIN, LocalDate.MAX);
     }

    public Map<Year, Double> getRevenueByYear(LocalDate from, LocalDate to){
        Map<Year, Double> revenue = new TreeMap<>();
        Map<String, String> bookingStatus = getBookingStatus();
        for (PaymentLog payment: getPaymentsBetween(from, to)){
            if(countAsRevenue(payment, bookingStatus)){
                //add this payment to its year
                Year year = Year.from(payment.getPaymentDate());
                revenue.put(year, revenue.getOrDefault(year, 0.0) +  payment.getAmount());
            }
        }
        return revenue;
    }

    public Map<YearMonth, Double> getRevenueByMonth(){
        return getRevenueByMonth(LocalDate.MIN, LocalDate.MAX);
    }

    public Map<YearMonth, Double> getRevenueByMonth(LocalDate from, LocalDate to){
        Map<YearMonth, Double> revenue = new TreeMap<>();
         Map<String, String> bookingStatus = getBookingStatus();
        for (PaymentLog payment: getPaymentsBetween(from, to)){
            if(countAsRevenue(payment, bookingStatus)){
                //add this payment to its month
                YearMonth month = YearMonth.from(payment.getPaymentDate());
                revenue.put(month, revenue.getOrDefault(month, 0.0) +  payment.getAmount());
            }
        }
        return revenue;
    }

    public Map<String, Double> getRevenueByClass(){
        return getRevenueByClass(LocalDate.MIN, LocalDate.MAX);
    }
    
    public Map<String, Double> getRevenueByClass(LocalDate from, LocalDate to){
        Map<String, Double> revenue = new TreeMap<>();
        Map<String, String> bookingStatus = getBookingStatus();
        for (PaymentLog payment: getPaymentsBetween(from, to)){
            if(countAsRevenue(payment, bookingStatus)){
                //add this payment to its classID
                String classID = payment.getClassID();
                revenue.put(classID, revenue.getOrDefault(classID, 0.0) + payment.getAmount());
            }
        }
        return revenue;
    } 

    public Map<String, Integer> getStudentCountByClass(){
        return getStudentCountByClass(LocalDate.MIN, LocalDate.MAX);
    }

    public Map<String, Integer> getStudentCountByClass(LocalDate from, LocalDate to){
        Map<String, Set<String>> studentsByClass = new TreeMap<>();
        Map<String, String> bookingStatus = getBookingStatus();
        for (PaymentLog payment : getPaymentsBetween(from, to)) {
            if (countAsRevenue(payment, bookingStatus)) {
                // add this student to their class's set (a set ignores duplicates)
                // k -> new HashSet<>() = k is the input, -> separate the input form what the function does, new HashSet is what it returns
                studentsByClass.computeIfAbsent(payment.getClassID(), k -> new HashSet<>())
                               .add(payment.getStudentID());
            }
        }

        // turn each class's set of students into a count
        Map<String, Integer> counts = new TreeMap<>();
        for (Map.Entry<String, Set<String>> e : studentsByClass.entrySet()) {
            counts.put(e.getKey(), e.getValue().size());
        }
        return counts;
    }

    public Map<String, Double> getRevenueByMethod(){
        return getRevenueByMethod(LocalDate.MIN, LocalDate.MAX);
    }
    

    public Map<String, Double> getRevenueByMethod(LocalDate from, LocalDate to){
        Map<String, Double> revenue = new TreeMap<>();
        Map<String, String> bookingStatus = getBookingStatus();
        for (PaymentLog payment: getPaymentsBetween(from, to)){
            if(countAsRevenue(payment, bookingStatus)){
                //add this payment to its method
                String method = payment.getPaymentMethod();
                revenue.put(method, revenue.getOrDefault(method, 0.0) + payment.getAmount());
            }
        }
        return revenue;
    } 

    public Map<YearMonth, Map<String, Double>> getRevenueByMonthClass(){
         return getRevenueByMonthClass(LocalDate.MIN, LocalDate.MAX);
    }
    
    public Map<YearMonth, Map<String, Double>> getRevenueByMonthClass(LocalDate from, LocalDate to){
        Map<YearMonth, Map<String, Double>> revenueClass = new TreeMap<>();
        Map<String, String> bookingStatus = getBookingStatus();
        for(PaymentLog payment: getPaymentsBetween(from, to)){
            if(countAsRevenue(payment, bookingStatus)){
                YearMonth month = YearMonth.from(payment.getPaymentDate());
                Map<String, Double> byClass = revenueClass.computeIfAbsent(month, k -> new TreeMap<>());
                String classID = payment.getClassID();
                byClass.put(classID, byClass.getOrDefault(classID, 0.0) + payment.getAmount());
            }

        }
        return revenueClass;
    }

}
 
 