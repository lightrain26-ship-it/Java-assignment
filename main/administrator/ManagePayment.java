package administrator;

import common_code.CRUD;
import common_code.FileMenu;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

//View and search payment records (Administrator can only view, cannot add / update / delete)
public class ManagePayment {
    private String userID;
    private String userRole;
    private File paymentFile = new File("data", FileMenu.PAYMENT);
    private int brokenLines = 0;        //How many broken lines were ignored in the last getAllPayments()

    //CONSTRUCTOR
    //Only Administrators can use this service. Save the user that is logged in
    public ManagePayment(String userID, String userRole) {
        if (!userRole.equals("Administrators")) {
            throw new SecurityException("Access denied. Only administrators can view payment records");
        }
        this.userID = userID;
        this.userRole = userRole;
    }

    public int getBrokenLines() {
        return brokenLines;
    }

    //View all payments. A broken line is ignored (and counted), the other lines are still read
    public List<PaymentRecord> getAllPayments() {
        List<PaymentRecord> payments = new ArrayList<>();
        brokenLines = 0;

        List<String[]> rows = CRUD.readFile(paymentFile);
        if (rows.isEmpty()) {
            return payments;
        }
        int columns = rows.get(0).length;
        for (int i = 1; i < rows.size(); i++) {
            String[] row = rows.get(i);
            if (row.length != columns) {
                brokenLines++;
                continue;
            }
            try {
                payments.add(PaymentRecord.fromRow(row));
            } catch (RuntimeException e) {
                brokenLines++;          //for example the amount is not a number or the date is not a real date
            }
        }
        return payments;
    }

    //HELPER METHODS
    //Values for the Method dropdown (every different method that is really inside payment.txt)
    public List<String> getMethods() {
        List<String> methods = new ArrayList<>();
        for (PaymentRecord payment : getAllPayments()) {
            String method = payment.getMethod();
            if (method != null && !method.trim().isEmpty() && !methods.contains(method.trim())) {
                methods.add(method.trim());
            }
        }
        return methods;
    }

    //Search/filter payment records by optional keyword and payment method (AND logic)
    public List<PaymentRecord> searchPayments(String keyword, String method) {
        String cleanKeyword = (keyword == null) ? "" : keyword.trim();
        String cleanMethod = (method == null) ? "" : method.trim();

        boolean hasKeyword = !cleanKeyword.isEmpty();
        boolean allMethod = cleanMethod.isEmpty()
                || cleanMethod.equalsIgnoreCase("All")
                || cleanMethod.equalsIgnoreCase("All payment methods");

        List<PaymentRecord> results = new ArrayList<>();
        for (PaymentRecord payment : getAllPayments()) {
            if (hasKeyword && !payment.matches(cleanKeyword)) {
                continue;
            }
            if (!allMethod && (payment.getMethod() == null || !payment.getMethod().trim().equalsIgnoreCase(cleanMethod))) {
                continue;
            }
            results.add(payment);
        }
        return results;
    }
}