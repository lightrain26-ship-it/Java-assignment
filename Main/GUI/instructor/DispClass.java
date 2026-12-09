// package GUI.instructor;

// import system.instructor.MAClass;

// import system.instructor.ManageSchedules;
// import java.awt.Window;
// import javax.swing.JOptionPane;
// import javax.swing.SwingUtilities;

// public class DispClass extends javax.swing.JPanel {

//     /**
//      * Creates new form DispSchedule
//      */
    
    
//     private MAClass mc;
//     private String instID;
    
//     //just need to pass the entire class cuz it already have the inst id, I already filter it base on the id as well so it should be safe
//     public DispClass(String instID, MAClass mc) {
//         initComponents();
//         this.instID = instID;
//         this.mc = mc;
//         setInfo();
//     }

//     @SuppressWarnings("unchecked")
//     // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
//     private void initComponents() {

//         jLabel1 = new javax.swing.JLabel();
//         jLabel2 = new javax.swing.JLabel();
//         jLabel4 = new javax.swing.JLabel();
//         jLabel5 = new javax.swing.JLabel();
//         jLabel6 = new javax.swing.JLabel();
//         jLabel7 = new javax.swing.JLabel();
//         jLabel8 = new javax.swing.JLabel();
//         classNamelbl = new javax.swing.JLabel();
//         disciplinelbl = new javax.swing.JLabel();
//         gradelbl = new javax.swing.JLabel();
//         studNumlbl = new javax.swing.JLabel();
//         datelbl = new javax.swing.JLabel();
//         timelbl = new javax.swing.JLabel();
//         roomlbl = new javax.swing.JLabel();
//         jLabel9 = new javax.swing.JLabel();
//         edatelbl = new javax.swing.JLabel();
//         jLabel3 = new javax.swing.JLabel();
//         totSchedulelbl = new javax.swing.JLabel();
//         viewbtn = new javax.swing.JButton();
//         jSeparator1 = new javax.swing.JSeparator();
//         jSeparator2 = new javax.swing.JSeparator();
//         jSeparator3 = new javax.swing.JSeparator();
//         jSeparator4 = new javax.swing.JSeparator();

//         setBackground(new java.awt.Color(255, 255, 255));
//         setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.black, null));
//         setName("ooo"); // NOI18N

//         jLabel1.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
//         jLabel1.setText("Class      :");
//         jLabel1.setName("ooo"); // NOI18N

//         jLabel2.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
//         jLabel2.setText("Start Date: ");
//         jLabel2.setName("ooo"); // NOI18N

//         jLabel4.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
//         jLabel4.setText("Students: ");
//         jLabel4.setName("ooo"); // NOI18N
//         jLabel4.setOpaque(true);

//         jLabel5.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
//         jLabel5.setText("Discipline:");
//         jLabel5.setName("ooo"); // NOI18N

//         jLabel6.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
//         jLabel6.setText("Grade");
//         jLabel6.setName("ooo"); // NOI18N

//         jLabel7.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
//         jLabel7.setText("Time:");
//         jLabel7.setName("ooo"); // NOI18N

//         jLabel8.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
//         jLabel8.setText("Room:");
//         jLabel8.setName("ooo"); // NOI18N

//         classNamelbl.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
//         classNamelbl.setText("className");
//         classNamelbl.setName("ooo"); // NOI18N

//         disciplinelbl.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
//         disciplinelbl.setText("disciplline");
//         disciplinelbl.setName("ooo"); // NOI18N

//         gradelbl.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
//         gradelbl.setText("Grade");
//         gradelbl.setName("ooo"); // NOI18N

//         studNumlbl.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
//         studNumlbl.setText("int number");
//         studNumlbl.setName("ooo"); // NOI18N

//         datelbl.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
//         datelbl.setText("yyyy-MM-dd");
//         datelbl.setName("ooo"); // NOI18N

//         timelbl.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
//         timelbl.setText("HH:mm:ss");
//         timelbl.setName("ooo"); // NOI18N

//         roomlbl.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
//         roomlbl.setText("Room ID");
//         roomlbl.setName("ooo"); // NOI18N

//         jLabel9.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
//         jLabel9.setText("End Date:");
//         jLabel9.setName("ooo"); // NOI18N

//         edatelbl.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
//         edatelbl.setText("yyyy-MM-dd");
//         edatelbl.setName("ooo"); // NOI18N

//         jLabel3.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
//         jLabel3.setText("Total Active Schedules:");

//         totSchedulelbl.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
//         totSchedulelbl.setText("number of schedules inside this class");

//         viewbtn.setText("View Schedule");
//         viewbtn.addActionListener(this::viewbtnActionPerformed);

//         javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
//         this.setLayout(layout);
//         layout.setHorizontalGroup(
//             layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//             .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 620, javax.swing.GroupLayout.PREFERRED_SIZE)
//             .addGroup(layout.createSequentialGroup()
//                 .addContainerGap()
//                 .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                     .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                         .addGroup(layout.createSequentialGroup()
//                             .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
//                                 .addGroup(layout.createSequentialGroup()
//                                     .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                                         .addComponent(jLabel5)
//                                         .addComponent(jLabel6)
//                                         .addComponent(jLabel1))
//                                     .addGap(18, 18, 18)
//                                     .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
//                                         .addComponent(classNamelbl, javax.swing.GroupLayout.PREFERRED_SIZE, 235, javax.swing.GroupLayout.PREFERRED_SIZE)
//                                         .addComponent(disciplinelbl, javax.swing.GroupLayout.DEFAULT_SIZE, 239, Short.MAX_VALUE)
//                                         .addComponent(gradelbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
//                                     .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED))
//                                 .addGroup(layout.createSequentialGroup()
//                                     .addComponent(jLabel8)
//                                     .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
//                                     .addComponent(roomlbl, javax.swing.GroupLayout.PREFERRED_SIZE, 211, javax.swing.GroupLayout.PREFERRED_SIZE)
//                                     .addGap(35, 35, 35)))
//                             .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                                 .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
//                                     .addGap(0, 0, Short.MAX_VALUE)
//                                     .addComponent(jLabel2)
//                                     .addGap(25, 25, 25)
//                                     .addComponent(datelbl, javax.swing.GroupLayout.PREFERRED_SIZE, 179, javax.swing.GroupLayout.PREFERRED_SIZE)
//                                     .addGap(3, 3, 3))
//                                 .addGroup(layout.createSequentialGroup()
//                                     .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
//                                     .addGap(27, 27, 27)
//                                     .addComponent(studNumlbl))
//                                 .addGroup(layout.createSequentialGroup()
//                                     .addComponent(jLabel7)
//                                     .addGap(57, 57, 57)
//                                     .addComponent(timelbl, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE))
//                                 .addGroup(layout.createSequentialGroup()
//                                     .addComponent(jLabel9)
//                                     .addGap(32, 32, 32)
//                                     .addComponent(edatelbl, javax.swing.GroupLayout.PREFERRED_SIZE, 186, javax.swing.GroupLayout.PREFERRED_SIZE)))
//                             .addGap(18, 18, 18))
//                         .addGroup(layout.createSequentialGroup()
//                             .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
//                                 .addComponent(jSeparator3, javax.swing.GroupLayout.Alignment.LEADING)
//                                 .addComponent(jSeparator2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 620, Short.MAX_VALUE))
//                             .addGap(0, 0, Short.MAX_VALUE))
//                         .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
//                             .addComponent(jLabel3)
//                             .addGap(27, 27, 27)
//                             .addComponent(totSchedulelbl, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
//                             .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
//                             .addComponent(viewbtn)
//                             .addGap(25, 25, 25)))
//                     .addComponent(jSeparator4, javax.swing.GroupLayout.PREFERRED_SIZE, 620, javax.swing.GroupLayout.PREFERRED_SIZE)))
//         );
//         layout.setVerticalGroup(
//             layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//             .addGroup(layout.createSequentialGroup()
//                 .addContainerGap()
//                 .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
//                     .addGroup(layout.createSequentialGroup()
//                         .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                             .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
//                                 .addComponent(jLabel1)
//                                 .addComponent(classNamelbl))
//                             .addComponent(jLabel2)
//                             .addComponent(datelbl))
//                         .addGap(3, 3, 3)
//                         .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
//                         .addGap(2, 2, 2)
//                         .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
//                             .addComponent(jLabel5)
//                             .addComponent(disciplinelbl)))
//                     .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                         .addComponent(jLabel9)
//                         .addComponent(edatelbl)))
//                 .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
//                 .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 9, javax.swing.GroupLayout.PREFERRED_SIZE)
//                 .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                     .addGroup(layout.createSequentialGroup()
//                         .addGap(34, 34, 34)
//                         .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
//                             .addComponent(jLabel4)
//                             .addComponent(studNumlbl)))
//                     .addGroup(layout.createSequentialGroup()
//                         .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
//                             .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
//                             .addComponent(gradelbl)
//                             .addComponent(jLabel7)
//                             .addComponent(timelbl))
//                         .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
//                         .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
//                         .addGap(0, 0, 0)
//                         .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                             .addComponent(roomlbl, javax.swing.GroupLayout.Alignment.TRAILING)
//                             .addComponent(jLabel8))))
//                 .addGap(6, 6, 6)
//                 .addComponent(jSeparator4, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
//                 .addGap(0, 0, Short.MAX_VALUE)
//                 .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
//                     .addComponent(viewbtn)
//                     .addComponent(totSchedulelbl)
//                     .addComponent(jLabel3))
//                 .addGap(20, 20, 20))
//         );
//     }// </editor-fold>//GEN-END:initComponents

//     private void viewbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewbtnActionPerformed
//         //maybe check for the date, it must be within 2 days period, more than that ccannot mark the attendance
        
//         ManageSchedules manage = new ManageSchedules(mc.getInstructor().getId());
//         if(manage.viewSchedules(mc.getID()).isEmpty()){
//             JOptionPane.showMessageDialog(null, "No Schedules available");
//             return;
//         }
        
//         ClassSchedules cs  = new ClassSchedules(instID, mc);
//         cs.setVisible(true);
        
//         //A JPanel cannot dispose a JFrame directly unless it has a reference to its owning Window.
//         Window window = SwingUtilities.getWindowAncestor(this);

//         if (window != null) {
//             window.setVisible(false);
//         }
//     }//GEN-LAST:event_viewbtnActionPerformed
    

//     private void setInfo(){
//         classNamelbl.setText(mc.getClassName());
//         disciplinelbl.setText(mc.getDiscipline());
//         datelbl.setText(mc.getStartDate().getDayOfWeek() + ", " +mc.getStartDate().toString());
//         edatelbl.setText(mc.getEndDate().getDayOfWeek() + ", " +mc.getEndDate().toString());
//         gradelbl.setText(mc.getGrade());
//         timelbl.setText(mc.getStartTime().toString() +"-"+ mc.getEndTime().toString());
//         roomlbl.setText(mc.getRoom().getName() +" ("+ mc.getRoom().getName() + ")");
//         studNumlbl.setText(Integer.toString(mc.getMaxStudent()));
//         totSchedulelbl.setText(Integer.toString(mc.countSchedule()));
//     }
    
//     // Variables declaration - do not modify//GEN-BEGIN:variables
//     private javax.swing.JLabel classNamelbl;
//     private javax.swing.JLabel datelbl;
//     private javax.swing.JLabel disciplinelbl;
//     private javax.swing.JLabel edatelbl;
//     private javax.swing.JLabel gradelbl;
//     private javax.swing.JLabel jLabel1;
//     private javax.swing.JLabel jLabel2;
//     private javax.swing.JLabel jLabel3;
//     private javax.swing.JLabel jLabel4;
//     private javax.swing.JLabel jLabel5;
//     private javax.swing.JLabel jLabel6;
//     private javax.swing.JLabel jLabel7;
//     private javax.swing.JLabel jLabel8;
//     private javax.swing.JLabel jLabel9;
//     private javax.swing.JSeparator jSeparator1;
//     private javax.swing.JSeparator jSeparator2;
//     private javax.swing.JSeparator jSeparator3;
//     private javax.swing.JSeparator jSeparator4;
//     private javax.swing.JLabel roomlbl;
//     private javax.swing.JLabel studNumlbl;
//     private javax.swing.JLabel timelbl;
//     private javax.swing.JLabel totSchedulelbl;
//     private javax.swing.JButton viewbtn;
//     // End of variables declaration//GEN-END:variables
// }
