// /*
//  * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
//  * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
//  */
// package GUI.instructor;

// import system.instructor.*;

// import java.awt.Dimension;
// import javax.swing.BoxLayout;

// /**
//  *
//  * @author ASUS
//  */
// public class ClassSchedules extends javax.swing.JFrame {

//     private MAClass mc;
//     //private DispSches ds;
//     private String instID;
    
//     public ClassSchedules(String instID, MAClass mc) {
//         initComponents();
        
//         this.mc = mc;
//         this.instID = instID;
//         setInfo();
//         loadSchedule();
//     }

//     @SuppressWarnings("unchecked")
//     // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
//     private void initComponents() {

//         jPanel1 = new javax.swing.JPanel();
//         namelbl = new javax.swing.JLabel();
//         disclbl = new javax.swing.JLabel();
//         clcsp = new javax.swing.JScrollPane();
//         scheContainer = new javax.swing.JPanel();

//         setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

//         namelbl.setFont(new java.awt.Font("Franklin Gothic Demi Cond", 0, 36)); // NOI18N
//         namelbl.setText("Name");

//         disclbl.setFont(new java.awt.Font("Franklin Gothic Demi Cond", 0, 18)); // NOI18N
//         disclbl.setText("Discipline");

//         clcsp.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
//         clcsp.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

//         javax.swing.GroupLayout scheContainerLayout = new javax.swing.GroupLayout(scheContainer);
//         scheContainer.setLayout(scheContainerLayout);
//         scheContainerLayout.setHorizontalGroup(
//             scheContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//             .addGap(0, 647, Short.MAX_VALUE)
//         );
//         scheContainerLayout.setVerticalGroup(
//             scheContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//             .addGap(0, 456, Short.MAX_VALUE)
//         );

//         clcsp.setViewportView(scheContainer);

//         javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
//         jPanel1.setLayout(jPanel1Layout);
//         jPanel1Layout.setHorizontalGroup(
//             jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//             .addGroup(jPanel1Layout.createSequentialGroup()
//                 .addGap(25, 25, 25)
//                 .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
//                     .addComponent(clcsp, javax.swing.GroupLayout.DEFAULT_SIZE, 649, Short.MAX_VALUE)
//                     .addComponent(namelbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
//                     .addComponent(disclbl, javax.swing.GroupLayout.PREFERRED_SIZE, 638, javax.swing.GroupLayout.PREFERRED_SIZE))
//                 .addContainerGap(36, Short.MAX_VALUE))
//         );
//         jPanel1Layout.setVerticalGroup(
//             jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//             .addGroup(jPanel1Layout.createSequentialGroup()
//                 .addGap(30, 30, 30)
//                 .addComponent(namelbl)
//                 .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
//                 .addComponent(disclbl)
//                 .addGap(18, 18, 18)
//                 .addComponent(clcsp, javax.swing.GroupLayout.PREFERRED_SIZE, 458, javax.swing.GroupLayout.PREFERRED_SIZE)
//                 .addContainerGap(41, Short.MAX_VALUE))
//         );

//         javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
//         getContentPane().setLayout(layout);
//         layout.setHorizontalGroup(
//             layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//             .addGroup(layout.createSequentialGroup()
//                 .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
//                 .addGap(0, 0, Short.MAX_VALUE))
//         );
//         layout.setVerticalGroup(
//             layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//             .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
//         );

//         pack();
//     }// </editor-fold>//GEN-END:initComponents

//     private void loadSchedule(){
//         ManageSchedules ms = new ManageSchedules(instID);
//         int i =0;
//         for(Schedule s :ms.viewSchedules(mc.getID())){
//             ds = new DispSches(instID, s);
            
//             scheContainer.add(ds);
//             i++;
//         }
//         scheContainer.setLayout(new BoxLayout(scheContainer, BoxLayout.Y_AXIS));
//         clcsp.setPreferredSize(new Dimension(ds.getPreferredSize().width, 500));
//         scheContainer.setPreferredSize(new Dimension(ds.getPreferredSize().width, ds.getPreferredSize().height*(i-1)));
//     }
    
//     private void setInfo(){
//         namelbl.setText(mc.getClassName());
//         disclbl.setText(mc.getDiscipline() + "-" +mc.getGrade());
//     }

//     // Variables declaration - do not modify//GEN-BEGIN:variables
//     private javax.swing.JScrollPane clcsp;
//     private javax.swing.JLabel disclbl;
//     private javax.swing.JPanel jPanel1;
//     private javax.swing.JLabel namelbl;
//     private javax.swing.JPanel scheContainer;
//     // End of variables declaration//GEN-END:variables
// }
