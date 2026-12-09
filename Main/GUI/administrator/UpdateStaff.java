/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

package GUI.administrator;

import system.administrator.InstructorAccount;
import system.structure.StaffAccount;
import system.administrator.ManageAccount;
import system.administrator.ManageStaff;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;

/**
 *
 * @author LENOVO
 */

public class UpdateStaff extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(UpdateStaff.class.getName());
    private String userID;
    private String staffID;
    private ManageStaff mstaff;

    //CONSTRUCTOR
    // Empty constructor without parameter
    public UpdateStaff() {
        initComponents();
        setLocationRelativeTo(null);
    }

    //CONSTRUCTOR
    // Receive userID logged in, selected staffID, and load existing staff data
    public UpdateStaff(String userID, String staffID) {
        this.userID = userID;
        this.staffID = staffID;
        initComponents();
        setLocationRelativeTo(null);
        loadStaffDetails();
    }
    
    //HELPER METHODS
    // Load existing staff data into fields as initial values and show/hide Instructor fields
    private void loadStaffDetails() {
        try {
            this.mstaff = new ManageStaff(userID, "Administrators");
            gender.setModel(new DefaultComboBoxModel<>(ManageAccount.GENDERS));
            specialty.setModel(new DefaultComboBoxModel<>(ManageAccount.SPECIALTIES));
            grade.setModel(new DefaultComboBoxModel<>(ManageAccount.GRADES));

            StaffAccount staff = mstaff.findActiveStaff(staffID);
            role.setModel(new DefaultComboBoxModel<>(new String[]{staff.getRole()}));
            role.setSelectedItem(staff.getRole());
            role.setEnabled(false);

            name.setText(staff.getName());
            phone.setText(staff.getPhone());
            dob.setText(staff.getDob().toString());
            gender.setSelectedItem(staff.getGender());

            boolean isInstructor = staff instanceof InstructorAccount;
            specialtyLabel.setVisible(isInstructor);
            specialty.setVisible(isInstructor);
            gradeLabel.setVisible(isInstructor);
            grade.setVisible(isInstructor);

            if (isInstructor) {
                InstructorAccount ins = (InstructorAccount) staff;
                specialty.setSelectedItem(ins.getSpecialty());
                grade.setSelectedItem(ins.getGrade());
            } else {
                specialty.setSelectedIndex(0);
                grade.setSelectedIndex(0);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    //HELPER METHODS
    //Close page when opening another page
    private void openPage(javax.swing.JFrame nextFrame) {
        nextFrame.setVisible(true);
        this.dispose();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        header = new javax.swing.JPanel();
        headertitle = new javax.swing.JLabel();
        headerrole = new javax.swing.JLabel();
        name = new javax.swing.JTextField();
        nameLabel = new javax.swing.JLabel();
        title = new javax.swing.JLabel();
        role = new javax.swing.JComboBox<>();
        roleLabel = new javax.swing.JLabel();
        phone = new javax.swing.JTextField();
        phoneLabel = new javax.swing.JLabel();
        dob = new javax.swing.JTextField();
        dobLabel = new javax.swing.JLabel();
        gender = new javax.swing.JComboBox<>();
        genderLabel = new javax.swing.JLabel();
        specialty = new javax.swing.JComboBox<>();
        grade = new javax.swing.JComboBox<>();
        specialtyLabel = new javax.swing.JLabel();
        gradeLabel = new javax.swing.JLabel();
        Save = new javax.swing.JButton();
        Cancel = new javax.swing.JButton();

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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 109, Short.MAX_VALUE)
                .addComponent(headerrole)
                .addGap(19, 19, 19))
        );
        headerLayout.setVerticalGroup(
            headerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, headerLayout.createSequentialGroup()
                .addContainerGap(16, Short.MAX_VALUE)
                .addGroup(headerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(headertitle)
                    .addComponent(headerrole))
                .addGap(14, 14, 14))
        );

        name.addActionListener(this::nameActionPerformed);

        nameLabel.setText("Name:");

        title.setFont(new java.awt.Font("Bahnschrift", 1, 24)); // NOI18N
        title.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        title.setText("Update Staff");

        role.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        roleLabel.setText("Role:");

        phone.addActionListener(this::phoneActionPerformed);

        phoneLabel.setText("Phone Number:");

        dob.addActionListener(this::dobActionPerformed);

        dobLabel.setText("Date of Birth (YYYY-MM-DD):");

        gender.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        genderLabel.setText("Gender:");

        specialty.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        grade.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        grade.addActionListener(this::gradeActionPerformed);

        specialtyLabel.setText("Specialty:");

        gradeLabel.setText("Grade:");

        Save.setText("Save");
        Save.addActionListener(this::SaveActionPerformed);

        Cancel.setText("Cancel");
        Cancel.addActionListener(this::CancelActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(header, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(title, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(roleLabel)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(nameLabel)
                            .addComponent(phoneLabel)
                            .addComponent(dobLabel)
                            .addComponent(genderLabel)
                            .addComponent(specialtyLabel)
                            .addComponent(gradeLabel)
                            .addComponent(Cancel))
                        .addGap(32, 32, 32)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(gender, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(specialty, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(grade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(Save)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(role, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(name)
                                    .addComponent(phone, javax.swing.GroupLayout.DEFAULT_SIZE, 281, Short.MAX_VALUE)
                                    .addComponent(dob))))))
                .addContainerGap(22, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(header, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(title)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(nameLabel)
                    .addComponent(name, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(role, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(roleLabel))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(phone, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(phoneLabel))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(dob, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(dobLabel))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(gender, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(genderLabel))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(specialty, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(specialtyLabel))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(grade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(gradeLabel))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Cancel)
                    .addComponent(Save))
                .addContainerGap(15, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void nameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nameActionPerformed

    private void phoneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_phoneActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_phoneActionPerformed

    private void gradeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_gradeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_gradeActionPerformed

    private void dobActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dobActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_dobActionPerformed

    private void SaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SaveActionPerformed
        try {
            String staffName = name.getText();
            String phoneNum = phone.getText();
            String birthDate = dob.getText();
            String selectedGender = gender.getSelectedItem().toString();
            String selectedSpecialty = specialty.isVisible() ? specialty.getSelectedItem().toString() : null;
            String selectedGrade = grade.isVisible() ? grade.getSelectedItem().toString() : null;

            mstaff.updateStaff(staffID, staffName, phoneNum, birthDate, selectedGender, selectedSpecialty, selectedGrade);
            JOptionPane.showMessageDialog(this, "Staff successfully updated");
            openPage(new ManageStaffMenu(userID));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_SaveActionPerformed

    private void CancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CancelActionPerformed
        openPage(new ManageStaffMenu(userID));
    }//GEN-LAST:event_CancelActionPerformed

    /**
     * @param args the command line arguments
     */
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Cancel;
    private javax.swing.JButton Save;
    private javax.swing.JTextField dob;
    private javax.swing.JLabel dobLabel;
    private javax.swing.JComboBox<String> gender;
    private javax.swing.JLabel genderLabel;
    private javax.swing.JComboBox<String> grade;
    private javax.swing.JLabel gradeLabel;
    private javax.swing.JPanel header;
    private javax.swing.JLabel headerrole;
    private javax.swing.JLabel headertitle;
    private javax.swing.JTextField name;
    private javax.swing.JLabel nameLabel;
    private javax.swing.JTextField phone;
    private javax.swing.JLabel phoneLabel;
    private javax.swing.JComboBox<String> role;
    private javax.swing.JLabel roleLabel;
    private javax.swing.JComboBox<String> specialty;
    private javax.swing.JLabel specialtyLabel;
    private javax.swing.JLabel title;
    // End of variables declaration//GEN-END:variables
}
