/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

package GUI.administrator;

import system.administrator.ManagePayment;
import system.administrator.PaymentRecord;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.DefaultComboBoxModel;

/**
 *
 * @author LENOVO
 */

public class PaymentRecords extends javax.swing.JFrame {    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PaymentRecords.class.getName());
    private static final String[] TABLE_COLUMNS ={
        "Payment ID", "Booking ID", "Student ID", "Class ID",
        "Amount", "Payment Date", "Payment Method", "Status"
    };
    
    private String userID;
    private ManagePayment mpayment;
    private boolean isLoading = false;
    
    //CONSTRUCTOR
    //Empty constructor without parameter
    public PaymentRecords(){
        initComponents();
        setLocationRelativeTo(null);
    }

    //CONSTRUCTOR
    //Receive userID logged in, prepare GUI, and load payment records to the table
    public PaymentRecords(String userID){
        this.userID = userID;
        initComponents();
        setLocationRelativeTo(null);
        loadPaymentsFromSource();
    }
    
    //HELPER METHODS
    //Prepare ManagePayment and view all payment records to the table
    private void loadPaymentsFromSource(){
        try{
            this.mpayment = new ManagePayment(userID, "Administrators");
            List<PaymentRecord> allPayments = mpayment.getAllPayments();
            loadPaymentMethodFilter(allPayments);
            loadPaymentTable(allPayments);
        }catch(Exception ex){
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    //HELPER METHODS
    //Change empty or null values into N/A
    private String emptyValueFormat(Object value){
        if(value == null){
            return "N/A";
        }
        String text = value.toString().trim();
        if(text.isEmpty() || text.equals("-")){
            return "N/A";
        }
        return text;
    }
    //HELPER METHODS
    //Adjust column size according to value
    private void autoResizeColumns(javax.swing.JTable table) {
    table.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
    table.setRowHeight(24);

    for (int col = 0; col < table.getColumnCount(); col++) {
        int width = table.getTableHeader().getFontMetrics(table.getTableHeader().getFont())
                .stringWidth(table.getColumnName(col)) + 24;
        for (int row = 0; row < table.getRowCount(); row++) {
            Object val = table.getValueAt(row, col);
            int w = table.getFontMetrics(table.getFont()).stringWidth(val != null ? val.toString() : "") + 24;
            width = Math.max(width, w);
        }
        table.getColumnModel().getColumn(col).setPreferredWidth(Math.min(250, Math.max(75, width)));
    }
}
    
    //HELPER METHODS
    //Fill in jTable1 using PaymentRecord.toTableRow()
    private void loadPaymentTable(List<PaymentRecord> list){
        DefaultTableModel model = new DefaultTableModel(TABLE_COLUMNS, 0) {
            @Override
            public boolean isCellEditable(int row, int column){
                return false;
            }
        };

        if(list != null){
            for (PaymentRecord record : list){
                String[] paymentRow = record.toTableRow();
                Object[] rowData = new Object[TABLE_COLUMNS.length];
                for(int i = 0; i < TABLE_COLUMNS.length; i++){
                    rowData[i] = (i < paymentRow.length) ? emptyValueFormat(paymentRow[i]) : "N/A";
                }
                model.addRow(rowData);
            }
        }
        jTable1.setModel(model);autoResizeColumns(jTable1);
    }
    
    //HELPER METHODS
    //Close this page when opening another page
    private void openPage(javax.swing.JFrame nextFrame){
        nextFrame.setVisible(true);
        this.dispose();
    }
    
    //HELPER METHODS
    //PaymentMethod JComboBox
    private void loadPaymentMethodFilter(List<PaymentRecord> allPayments) {
        isLoading = true;
        try {
            List<String> methods = new ArrayList<>();
            methods.add("All payment methods");
            if (allPayments != null) {
                for (PaymentRecord record : allPayments) {
                    String[] row = record.toTableRow();
                    String method = (row.length > 6) ? emptyValueFormat(row[6]) : "N/A";
                    if (!method.equals("N/A") && !methods.contains(method)) {
                        methods.add(method);
                    }
                }
            }
            PaymentMethod.setModel(new DefaultComboBoxModel<>(methods.toArray(new String[0])));
            PaymentMethod.setSelectedIndex(0);
        } finally {
            isLoading = false;
        }
    }
    
    //HELPER METHODS
    //Combine keyword search and selected payment method filter from searchPayments
    private List<PaymentRecord> getFilteredPayments(String keyword, String selectedMethod) {
        String cleanKeyword = (keyword == null) ? "" : keyword.trim();
        String cleanMethod = (selectedMethod == null) ? "All payment methods" : selectedMethod;
        return mpayment.searchPayments(cleanKeyword, cleanMethod);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        header = new javax.swing.JPanel();
        headertitle = new javax.swing.JLabel();
        headerrole = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        title = new javax.swing.JLabel();
        SearchKeyword = new javax.swing.JTextField();
        Search = new javax.swing.JButton();
        Clear = new javax.swing.JButton();
        Exit = new javax.swing.JButton();
        PaymentMethod = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        header.setBackground(new java.awt.Color(0, 51, 102));

        headertitle.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        headertitle.setForeground(new java.awt.Color(255, 255, 255));
        headertitle.setText("Self Defense Academy Management System");

        headerrole.setForeground(new java.awt.Color(255, 255, 255));
        headerrole.setText("Administrator");

        javax.swing.GroupLayout headerLayout = new javax.swing.GroupLayout(header);
        header.setLayout(headerLayout);
        headerLayout.setHorizontalGroup(
            headerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(headerLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(headertitle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(headerrole)
                .addGap(19, 19, 19))
        );
        headerLayout.setVerticalGroup(
            headerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(headerLayout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(headerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(headertitle)
                    .addComponent(headerrole))
                .addContainerGap(15, Short.MAX_VALUE))
        );

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Payment ID", "Booking ID", "Student ID", "Class ID", "Amount (RM)", "Payment Date", "Payment Method", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.setColumnSelectionAllowed(true);
        jScrollPane1.setViewportView(jTable1);
        jTable1.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        if (jTable1.getColumnModel().getColumnCount() > 0) {
            jTable1.getColumnModel().getColumn(0).setResizable(false);
            jTable1.getColumnModel().getColumn(1).setResizable(false);
            jTable1.getColumnModel().getColumn(2).setResizable(false);
            jTable1.getColumnModel().getColumn(3).setResizable(false);
            jTable1.getColumnModel().getColumn(4).setResizable(false);
            jTable1.getColumnModel().getColumn(5).setResizable(false);
            jTable1.getColumnModel().getColumn(6).setResizable(false);
            jTable1.getColumnModel().getColumn(7).setResizable(false);
        }

        title.setFont(new java.awt.Font("Bahnschrift", 1, 24)); // NOI18N
        title.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        title.setText("View and Search Payment Records");

        SearchKeyword.addActionListener(this::SearchKeywordActionPerformed);

        Search.setText("Search");
        Search.addActionListener(this::SearchActionPerformed);

        Clear.setText("Clear");
        Clear.addActionListener(this::ClearActionPerformed);

        Exit.setText("Exit");
        Exit.addActionListener(this::ExitActionPerformed);

        PaymentMethod.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        PaymentMethod.addActionListener(this::PaymentMethodActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(SearchKeyword, javax.swing.GroupLayout.PREFERRED_SIZE, 352, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(Search)
                        .addGap(18, 18, 18)
                        .addComponent(Clear)
                        .addGap(18, 18, 18)
                        .addComponent(PaymentMethod, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(Exit)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 713, Short.MAX_VALUE)
                    .addComponent(title, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(33, Short.MAX_VALUE))
            .addComponent(header, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(header, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 31, Short.MAX_VALUE)
                .addComponent(title)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(SearchKeyword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Search)
                    .addComponent(PaymentMethod, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Clear))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 307, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(Exit)
                .addGap(11, 11, 11))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void SearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SearchActionPerformed
        try {
            String keyword = SearchKeyword.getText().trim();
            if (keyword.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Search keyword cannot be empty", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            String selectedMethod = PaymentMethod.getSelectedItem() != null
                    ? PaymentMethod.getSelectedItem().toString() : "All payment methods";
            List<PaymentRecord> result = getFilteredPayments(keyword, selectedMethod);
            loadPaymentTable(result);
            if (result.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No matching payment record found.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_SearchActionPerformed

    private void ExitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ExitActionPerformed
        openPage(new AdministratorMenu(userID));
    }//GEN-LAST:event_ExitActionPerformed

    private void SearchKeywordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SearchKeywordActionPerformed
        SearchActionPerformed(evt);
    }//GEN-LAST:event_SearchKeywordActionPerformed

    private void ClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ClearActionPerformed
        isLoading = true;
        try {
            SearchKeyword.setText("");
            if (PaymentMethod.getItemCount() > 0) {
                PaymentMethod.setSelectedIndex(0);
            }
            loadPaymentTable(mpayment.getAllPayments());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            isLoading = false;
        }
    }//GEN-LAST:event_ClearActionPerformed

    private void PaymentMethodActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PaymentMethodActionPerformed
        if (isLoading) {
            return;
        }
        try {
            String keyword = SearchKeyword.getText().trim();
            String selectedMethod = PaymentMethod.getSelectedItem() != null
                    ? PaymentMethod.getSelectedItem().toString()
                    : "All payment methods";
            List<PaymentRecord> result = getFilteredPayments(keyword, selectedMethod);
            loadPaymentTable(result);
            if (result.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No matching payment record found.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_PaymentMethodActionPerformed

    /**
     * @param args the command line arguments
     */

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Clear;
    private javax.swing.JButton Exit;
    private javax.swing.JComboBox<String> PaymentMethod;
    private javax.swing.JButton Search;
    private javax.swing.JTextField SearchKeyword;
    private javax.swing.JPanel header;
    private javax.swing.JLabel headerrole;
    private javax.swing.JLabel headertitle;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel title;
    // End of variables declaration//GEN-END:variables
}
