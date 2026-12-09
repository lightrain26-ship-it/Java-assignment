/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

package GUI.administrator;

import system.administrator.ManageStaff;
import system.structure.StaffAccount;
import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author LENOVO
 */

public class ManageStaffMenu extends javax.swing.JFrame {
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ManageStaffMenu.class.getName());
    private static final String[] TABLE_COLUMNS = {
        "Staff ID", "Role", "Name", "Email", "Phone Number", 
        "Date of Birth", "Gender", "Specialty", "Grade", "Date Joined"
    };
    
    private String userID;          //Store AdminID currently logged in
    private ManageStaff mstaff;        
    private List<StaffAccount> displayedStaff = new ArrayList<>();      //Store list of staff displayed in table
    private boolean isLoading = false;
    //CONSTRUCTOR
    //Empty constructor without parameter
    public ManageStaffMenu(){
        initComponents();
        setLocationRelativeTo(null);
    }
    
    //CONSTRUCTOR
    //Receive AdminID logged in, prepare GUI and fill the table
    public ManageStaffMenu(String userID){
        this.userID = userID;
        initComponents();
        setLocationRelativeTo(null);
        SearchAndViewStaff();
    }
    
    //HELPER METHODS
    //Prepare object, comboBox role, and display data in the table
    private void SearchAndViewStaff(){
        try{
            this.mstaff = new ManageStaff(userID, "Administrators");
            loadRoleFilter();
            loadStaffTable(mstaff.getAllStaff());
        }catch(Exception ex){
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error: ", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    //HELPER METHODS
    //Fill comboBox filter with roles
    private void loadRoleFilter() {
        isLoading = true;
        try {
            List<String> roleFilter = new ArrayList<>();
            roleFilter.add("All roles");
            if (mstaff != null) {
                for (String role : mstaff.getAllowedRoles()) {
                    roleFilter.add(role);
                }
            }
            status.setModel(new DefaultComboBoxModel<>(roleFilter.toArray(new String[0])));
            status.setSelectedIndex(0);
        } finally {
            isLoading = false;
        }
    }

    
    //HELPER METHODS
    //Set empty values into N/A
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
    //Load Staff table according to view and search result
    private void loadStaffTable(List<StaffAccount> list){
        this.displayedStaff = (list != null) ? list : new ArrayList<>();
        DefaultTableModel model = new DefaultTableModel(TABLE_COLUMNS, 0){
            @Override
            public boolean isCellEditable(int row, int column){
                return false;
            }
        };
        
        for(StaffAccount staff : this.displayedStaff){
            Object[] staffRow = staff.toTableRow(); 
            Object[] rowData = new Object[TABLE_COLUMNS.length];
            for(int i=0; i<TABLE_COLUMNS.length; i++){
                rowData[i] = (i<staffRow.length) ? emptyValueFormat(staffRow[i]) : "N/A";
            }
            model.addRow(rowData);
        }
        jTable2.setModel(model);
        autoResizeColumns(jTable2);
    }
    
    //HELPER METHODS
    //Automatically adjust column size 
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
    //Close current page when opening other page
    private void openPage(javax.swing.JFrame nextPage){
        nextPage.setVisible(true);
        this.dispose();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        header = new javax.swing.JPanel();
        headertitle = new javax.swing.JLabel();
        headerrole = new javax.swing.JLabel();
        titlelabel = new javax.swing.JLabel();
        SearchStaff = new javax.swing.JButton();
        SearchKeyword = new javax.swing.JTextField();
        status = new javax.swing.JComboBox<>();
        ClearStaff = new javax.swing.JButton();
        ViewStaff = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        Exit = new javax.swing.JButton();
        AddStaff = new javax.swing.JButton();
        UpdateStaff = new javax.swing.JButton();
        DeleteStaff = new javax.swing.JButton();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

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
                .addGap(18, 18, 18)
                .addComponent(headertitle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(headerrole)
                .addGap(22, 22, 22))
        );
        headerLayout.setVerticalGroup(
            headerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, headerLayout.createSequentialGroup()
                .addContainerGap(9, Short.MAX_VALUE)
                .addGroup(headerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(headerrole)
                    .addComponent(headertitle))
                .addGap(12, 12, 12))
        );

        titlelabel.setFont(new java.awt.Font("Bahnschrift", 1, 24)); // NOI18N
        titlelabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        titlelabel.setText("Manage Staff");

        SearchStaff.setText("Search");
        SearchStaff.addActionListener(this::SearchStaffActionPerformed);

        SearchKeyword.addActionListener(this::SearchKeywordActionPerformed);

        status.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        status.addActionListener(this::statusActionPerformed);

        ClearStaff.setText("Clear");
        ClearStaff.addActionListener(this::ClearStaffActionPerformed);

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Staff ID", "Role", "Name", "Email", "Phone Number", "Date of Birth", "Gender", "Specialty", "Grade", "Date Joined"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable2.setColumnSelectionAllowed(true);
        ViewStaff.setViewportView(jTable2);
        jTable2.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        if (jTable2.getColumnModel().getColumnCount() > 0) {
            jTable2.getColumnModel().getColumn(0).setResizable(false);
            jTable2.getColumnModel().getColumn(1).setResizable(false);
            jTable2.getColumnModel().getColumn(2).setResizable(false);
            jTable2.getColumnModel().getColumn(3).setResizable(false);
            jTable2.getColumnModel().getColumn(4).setResizable(false);
            jTable2.getColumnModel().getColumn(5).setResizable(false);
            jTable2.getColumnModel().getColumn(6).setResizable(false);
            jTable2.getColumnModel().getColumn(7).setResizable(false);
            jTable2.getColumnModel().getColumn(8).setResizable(false);
            jTable2.getColumnModel().getColumn(9).setResizable(false);
        }

        Exit.setText("Exit");
        Exit.addActionListener(this::ExitActionPerformed);

        AddStaff.setText("Add");
        AddStaff.addActionListener(this::AddStaffActionPerformed);

        UpdateStaff.setText("Update");
        UpdateStaff.addActionListener(this::UpdateStaffActionPerformed);

        DeleteStaff.setText("Delete");
        DeleteStaff.addActionListener(this::DeleteStaffActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(header, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(Exit)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(titlelabel, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addComponent(SearchKeyword, javax.swing.GroupLayout.PREFERRED_SIZE, 246, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(status, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(SearchStaff)
                                .addGap(18, 18, 18)
                                .addComponent(ClearStaff)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 119, Short.MAX_VALUE)
                                .addComponent(AddStaff)
                                .addGap(18, 18, 18)
                                .addComponent(UpdateStaff)
                                .addGap(18, 18, 18)
                                .addComponent(DeleteStaff))
                            .addComponent(ViewStaff, javax.swing.GroupLayout.Alignment.LEADING))
                        .addGap(24, 24, 24))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(header, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(17, 17, 17)
                .addComponent(titlelabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(DeleteStaff)
                        .addComponent(UpdateStaff)
                        .addComponent(AddStaff))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(SearchKeyword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(status, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(SearchStaff)
                        .addComponent(ClearStaff)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(ViewStaff, javax.swing.GroupLayout.PREFERRED_SIZE, 325, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(Exit)
                .addContainerGap(14, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void SearchStaffActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SearchStaffActionPerformed
        try {
            String keyword = SearchKeyword.getText().trim();
            if (keyword.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Search keyword cannot be empty", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            String selectedRole = (status.getSelectedItem() != null) ? status.getSelectedItem().toString() : "All roles";
            List<StaffAccount> foundList = mstaff.searchStaff(keyword, selectedRole);
            loadStaffTable(foundList);
            if (foundList.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No matching staff record found");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_SearchStaffActionPerformed

    private void SearchKeywordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SearchKeywordActionPerformed
        SearchStaffActionPerformed(evt);
    }//GEN-LAST:event_SearchKeywordActionPerformed

    private void statusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_statusActionPerformed
        if (isLoading) {
            return;
        }
        try {
            String keyword = SearchKeyword.getText().trim();
            String selectedRole = (status.getSelectedItem() != null) ? status.getSelectedItem().toString() : "All roles";

            List<StaffAccount> result;
            if (keyword.isEmpty()) {
                result = selectedRole.equalsIgnoreCase("All roles")
                        ? mstaff.getAllStaff()
                        : mstaff.getStaffByRole(selectedRole);
            } else {
                result = mstaff.searchStaff(keyword, selectedRole);
            }
            loadStaffTable(result);
            if (result.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No matching staff record found");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_statusActionPerformed

    private void ClearStaffActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ClearStaffActionPerformed
        isLoading = true;
        try {
            SearchKeyword.setText("");
            if (status.getItemCount() > 0) {
                status.setSelectedIndex(0); // back to "All roles"
            }
            loadStaffTable(mstaff.getAllStaff());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            isLoading = false;
        }
    }//GEN-LAST:event_ClearStaffActionPerformed
 
    private void ExitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ExitActionPerformed
        openPage(new AdministratorMenu(userID));
    }//GEN-LAST:event_ExitActionPerformed

    private void AddStaffActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddStaffActionPerformed
        openPage(new AddStaff(userID));
    }//GEN-LAST:event_AddStaffActionPerformed

    private void UpdateStaffActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UpdateStaffActionPerformed
        int selectedRow = jTable2.getSelectedRow();
        if(selectedRow == -1){
            JOptionPane.showMessageDialog(this, "Please select a staff row in the table to update");
            return;
        }
        String staffID = jTable2.getValueAt(selectedRow, 0).toString();
        openPage(new UpdateStaff(userID, staffID));
    }//GEN-LAST:event_UpdateStaffActionPerformed

    private void DeleteStaffActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DeleteStaffActionPerformed
        int selectedRow = jTable2.getSelectedRow();
        if(selectedRow == -1){
            JOptionPane.showMessageDialog(this, "Please select a staff row to delete");
            return;
        }
        String staffID = jTable2.getValueAt(selectedRow, 0).toString();
        String staffName = jTable2.getValueAt(selectedRow, 2).toString();
        
        try{
            mstaff.checkDeletable(staffID);
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete "+staffID+" ("+staffName+")?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
            if(confirm != JOptionPane.YES_OPTION){
                return;
            }
            mstaff.deleteStaff(staffID);
            JOptionPane.showMessageDialog(this, "Staff successfully deleted");
            loadStaffTable(mstaff.getAllStaff());
        }catch(Exception ex){
            JOptionPane.showMessageDialog(this,ex.getMessage(), "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_DeleteStaffActionPerformed

    /**
     * @param args the command line arguments
     */

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AddStaff;
    private javax.swing.JButton ClearStaff;
    private javax.swing.JButton DeleteStaff;
    private javax.swing.JButton Exit;
    private javax.swing.JTextField SearchKeyword;
    private javax.swing.JButton SearchStaff;
    private javax.swing.JButton UpdateStaff;
    private javax.swing.JScrollPane ViewStaff;
    private javax.swing.JPanel header;
    private javax.swing.JLabel headerrole;
    private javax.swing.JLabel headertitle;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JComboBox<String> status;
    private javax.swing.JLabel titlelabel;
    // End of variables declaration//GEN-END:variables
}
