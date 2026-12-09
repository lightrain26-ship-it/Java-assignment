/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

package GUI.administrator;

import system.administrator.ManageAccount;
import system.administrator.ManageStudent;
import system.structure.StudentAccount;
import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author LENOVO
 */
public class ManageStudentMenu extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ManageStudentMenu.class.getName());
    private static final String[] TABLE_COLUMNS = {
        "Student ID", "Name", "Email", "Phone Number", 
        "Date of Birth", "Gender", "Specialty", "Grade", "Date Joined"
    };
    
    private String userID;
    private ManageStudent mstudent;
    private List<StudentAccount> displayedStudents = new ArrayList<>();
    private boolean isLoading = false;
    
    //CONSTRUCTOR
    //Empty constructor without parameter
    public ManageStudentMenu(){
        initComponents();
        setLocationRelativeTo(null);
    }
    
    //CONSTRUCTOR
    //Receive userID logged in, prepare GUI, and fill the table
    public ManageStudentMenu(String userID){
        this.userID = userID;
        initComponents();
        setLocationRelativeTo(null);
        searchAndViewStudents();
    }
    
    //HELPER METHODS
    //Prepare object, specialty, grade comboBoxes, and display data in the table
    private void searchAndViewStudents(){
        isLoading=true;
        try{
            this.mstudent = new ManageStudent(userID, "Administrators");
            loadSpecialtyFilter();
            loadGradeFilter();
            loadStudentTable(mstudent.getAllStudents());
        }catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }finally{
            isLoading=false;
        }
    }
    
    // Fill Specialty comboBox filter
    private void loadSpecialtyFilter(){
        List<String> specialtyList = new ArrayList<>();
        specialtyList.add("All specialties");
        for(String item : ManageAccount.SPECIALTIES) {
            specialtyList.add(item);
        }
        Specialty.setModel(new DefaultComboBoxModel<>(specialtyList.toArray(new String[0])));
        Specialty.setSelectedIndex(0);
    }
    
    private void loadGradeFilter(){
        List<String> gradeList = new ArrayList<>();
        gradeList.add("All grades");
        for(String item : ManageAccount.GRADES) {
            gradeList.add(item);
        }
        Grade.setModel(new DefaultComboBoxModel<>(gradeList.toArray(new String[0])));
        Grade.setSelectedIndex(0);
    }
    
    //HELPER METHODS
    // Format empty or null values into N/A
    private String emptyValueFormat(Object value) {
        if (value == null) {
            return "N/A";
        }
        String text = value.toString().trim();
        if (text.isEmpty() || text.equals("-")) {
            return "N/A";
        }
        return text;
    }
    
    //HELPER METHODS
    //Load Student table according to view or search filter result
    private void loadStudentTable(List<StudentAccount> list){
        this.displayedStudents = (list != null) ? list : new ArrayList<>();
        DefaultTableModel model = new DefaultTableModel(TABLE_COLUMNS, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for(StudentAccount student : this.displayedStudents){
            Object[] studentRow = student.toTableRow();
            Object[] rowData = new Object[TABLE_COLUMNS.length];
            for(int i = 0; i < TABLE_COLUMNS.length; i++){
                rowData[i] = (i < studentRow.length) ? emptyValueFormat(studentRow[i]) : "N/A";
            }
            model.addRow(rowData);
        }
        jTable2.setModel(model);
        autoResizeColumns(jTable2);
    }
    
    //HELPER MOETHODS
    //Help sizing the table according to size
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
    //Close page when opening another page
    private void openPage(javax.swing.JFrame nextFrame){
        nextFrame.setVisible(true);
        this.dispose();
    }
    
    //HELPER METHODS
    //Combine optional keyword, specialty, and grade filters from searchStudents
    private List<StudentAccount> getFilteredStudents(String keyword, String selectedSpecialty, String selectedGrade) {
        String cleanKeyword = (keyword == null) ? "" : keyword.trim();
        String cleanSpecialty = (selectedSpecialty == null) ? "All specialties" : selectedSpecialty;
        String cleanGrade = (selectedGrade == null) ? "All grades" : selectedGrade;
        return mstudent.searchStudents(cleanKeyword, cleanSpecialty, cleanGrade);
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
        AddStudent = new javax.swing.JButton();
        UpdateStudent = new javax.swing.JButton();
        DeleteStudent = new javax.swing.JButton();
        SearchStudent = new javax.swing.JButton();
        SearchKeyword = new javax.swing.JTextField();
        ClearSearch = new javax.swing.JButton();
        ViewStaff = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        Exit = new javax.swing.JButton();
        Specialty = new javax.swing.JComboBox<>();
        Grade = new javax.swing.JComboBox<>();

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
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(headerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(headerrole)
                    .addComponent(headertitle))
                .addGap(12, 12, 12))
        );

        titlelabel.setFont(new java.awt.Font("Bahnschrift", 1, 24)); // NOI18N
        titlelabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        titlelabel.setText("Manage Student");

        AddStudent.setText("Add");
        AddStudent.addActionListener(this::AddStudentActionPerformed);

        UpdateStudent.setText("Update");
        UpdateStudent.addActionListener(this::UpdateStudentActionPerformed);

        DeleteStudent.setText("Delete");
        DeleteStudent.addActionListener(this::DeleteStudentActionPerformed);

        SearchStudent.setText("Search");
        SearchStudent.addActionListener(this::SearchStudentActionPerformed);

        SearchKeyword.addActionListener(this::SearchKeywordActionPerformed);

        ClearSearch.setText("Clear");
        ClearSearch.addActionListener(this::ClearSearchActionPerformed);

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Student ID", "Name", "Email", "Phone Number", "Date of Birth", "Gender", "Specialty", "Grade", "Date Joined"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable2.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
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
        }

        Exit.setText("Exit");
        Exit.addActionListener(this::ExitActionPerformed);

        Specialty.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        Specialty.addActionListener(this::SpecialtyActionPerformed);

        Grade.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        Grade.addActionListener(this::GradeActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(header, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(titlelabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(Exit)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(ViewStaff)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(SearchKeyword, javax.swing.GroupLayout.PREFERRED_SIZE, 246, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(SearchStudent)
                        .addGap(18, 18, 18)
                        .addComponent(ClearSearch)
                        .addGap(19, 19, 19)
                        .addComponent(Specialty, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(Grade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 109, Short.MAX_VALUE)
                        .addComponent(AddStudent)
                        .addGap(18, 18, 18)
                        .addComponent(UpdateStudent)
                        .addGap(18, 18, 18)
                        .addComponent(DeleteStudent)))
                .addGap(24, 24, 24))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(header, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(titlelabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(SearchKeyword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(SearchStudent)
                    .addComponent(ClearSearch)
                    .addComponent(DeleteStudent)
                    .addComponent(UpdateStudent)
                    .addComponent(AddStudent)
                    .addComponent(Specialty, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Grade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(ViewStaff, javax.swing.GroupLayout.PREFERRED_SIZE, 325, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(Exit)
                .addContainerGap(14, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void AddStudentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddStudentActionPerformed
        openPage(new AddStudent(userID));
    }//GEN-LAST:event_AddStudentActionPerformed

    private void DeleteStudentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DeleteStudentActionPerformed
        int selectedRow = jTable2.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a student row to delete.");
            return;
        }
        String studentID = jTable2.getValueAt(selectedRow, 0).toString();
        String studentName = jTable2.getValueAt(selectedRow, 1).toString();

        try {
            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete " + studentID + " (" + studentName + ")?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION
            );
            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }
            mstudent.deleteStudent(studentID);
            JOptionPane.showMessageDialog(this, "Student successfully deleted.");
            loadStudentTable(mstudent.getAllStudents());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_DeleteStudentActionPerformed

    private void SearchStudentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SearchStudentActionPerformed
        try {
            String keyword = SearchKeyword.getText().trim();
            if (keyword.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Search keyword cannot be empty", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            String selectedSpecialty = (Specialty.getSelectedItem() != null) ? Specialty.getSelectedItem().toString() : "All specialties";
            String selectedGrade = (Grade.getSelectedItem() != null) ? Grade.getSelectedItem().toString() : "All grades";
            List<StudentAccount> foundList = getFilteredStudents(keyword, selectedSpecialty, selectedGrade);
            loadStudentTable(foundList);

            if (foundList.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No matching student record found.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_SearchStudentActionPerformed

    private void SearchKeywordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SearchKeywordActionPerformed
        SearchStudentActionPerformed(evt);
    }//GEN-LAST:event_SearchKeywordActionPerformed

    private void ClearSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ClearSearchActionPerformed
        isLoading=true;
        try{
            SearchKeyword.setText("");
            Specialty.setSelectedIndex(0);
            Grade.setSelectedIndex(0);
            loadStudentTable(mstudent.getAllStudents());
        }catch(Exception ex){
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }finally{
            isLoading=false;
        }
    }//GEN-LAST:event_ClearSearchActionPerformed
 
    private void ExitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ExitActionPerformed
        openPage(new AdministratorMenu(userID));
    }//GEN-LAST:event_ExitActionPerformed

    private void UpdateStudentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UpdateStudentActionPerformed
        int selectedRow = jTable2.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a student row in the table to update.");
            return;
        }
        String studentID = jTable2.getValueAt(selectedRow, 0).toString();
        openPage(new UpdateStudent(userID, studentID));
    }//GEN-LAST:event_UpdateStudentActionPerformed

    private void SpecialtyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SpecialtyActionPerformed
        if (isLoading) {
            return;
        }
        try {
            String keyword = SearchKeyword.getText().trim();
            String selectedSpecialty = (Specialty.getSelectedItem() != null) ? Specialty.getSelectedItem().toString() : "All specialties";
            String selectedGrade = (Grade.getSelectedItem() != null) ? Grade.getSelectedItem().toString() : "All grades";
            List<StudentAccount> foundList = getFilteredStudents(keyword, selectedSpecialty, selectedGrade);
            loadStudentTable(foundList);
            if (foundList.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No matching student record found.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_SpecialtyActionPerformed

    private void GradeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_GradeActionPerformed
        SpecialtyActionPerformed(evt);
    }//GEN-LAST:event_GradeActionPerformed

    /**
     * @param args the command line arguments
     */

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AddStudent;
    private javax.swing.JButton ClearSearch;
    private javax.swing.JButton DeleteStudent;
    private javax.swing.JButton Exit;
    private javax.swing.JComboBox<String> Grade;
    private javax.swing.JTextField SearchKeyword;
    private javax.swing.JButton SearchStudent;
    private javax.swing.JComboBox<String> Specialty;
    private javax.swing.JButton UpdateStudent;
    private javax.swing.JScrollPane ViewStaff;
    private javax.swing.JPanel header;
    private javax.swing.JLabel headerrole;
    private javax.swing.JLabel headertitle;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JLabel titlelabel;
    // End of variables declaration//GEN-END:variables
}
