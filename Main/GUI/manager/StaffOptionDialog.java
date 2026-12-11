package GUI.manager;

import java.awt.CardLayout;
import java.io.File;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import system.util.FileMenu;
import system.util.InputHelper;
import system.structure.LogRecord;
import system.manager.LogRecordService;
import system.manager.StaffRecordService;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */

/**
 *
 * @author User
 */
public class StaffOptionDialog extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(StaffOptionDialog.class.getName());
    
    private final LogRecordService logRecordService;
    private final StaffRecordService staffRecordService;
    private String selectedRecordID;
    
    private void loadOwnRecordTable(List<LogRecord> ownRecords){
       DefaultTableModel model = (DefaultTableModel) managerRecordTable.getModel();
       model.setRowCount(0);
       for (LogRecord ownRecord: ownRecords){
       model.addRow(new Object[]{ownRecord.getrecordID(),ownRecord.getActionType(),ownRecord.getAccountID(),
                                 ownRecord.getAccountName(),ownRecord.getAccountRole(),ownRecord.getActionDate(),
                                 ownRecord.getFieldChanged(), ownRecord.getOldValue(), ownRecord.getNewValue()});
               }
    }
    
    private void fileFieldFromOwnSelectedRow(){
      int row = managerRecordTable.getSelectedRow();
      //nothing selected
      if(row == -1){
      selectedRecordID =null;
      return; //stop here, nothing to fill in
      }
      selectedRecordID = managerRecordTable.getValueAt(row, 0).toString();
      String actionType = managerRecordTable.getValueAt(row, 1).toString();
      String accountID = managerRecordTable.getValueAt(row, 2).toString();
      String accountName = managerRecordTable.getValueAt(row, 3).toString();
      String accountRole = managerRecordTable.getValueAt(row, 4).toString();
      String actionDate = managerRecordTable.getValueAt(row, 5).toString();
      String fieldChanged = managerRecordTable.getValueAt(row,6).toString();
      String oldValue = managerRecordTable.getValueAt(row,7).toString();
      String newValue = managerRecordTable.getValueAt(row, 8).toString();

    }
    
    private void loadAdminRecordTable(List<LogRecord> adminRecords){
       DefaultTableModel model = (DefaultTableModel) adminRecordTable.getModel();
       model.setRowCount(0);
       for (LogRecord adminRecord: adminRecords){
       model.addRow(new Object[]{adminRecord.getrecordID(),adminRecord.getActionType(),adminRecord.getAccountID(),
                                 adminRecord.getAccountName(),adminRecord.getAccountRole(),adminRecord.getperformedBy(),
                                 adminRecord.getActionDate(),adminRecord.getFieldChanged(), adminRecord.getOldValue(), 
                                 adminRecord.getNewValue()});
               }
    }
    
    
    private void fileFieldFromAdminSelectedRow(){
      int row = adminRecordTable.getSelectedRow();
      //nothing selected
      if(row == -1){
      selectedRecordID =null;
      return; //stop here, nothing to fill in
      }
      selectedRecordID = adminRecordTable.getValueAt(row, 0).toString();
      String actionType = adminRecordTable.getValueAt(row, 1).toString();
      String accountID = adminRecordTable.getValueAt(row, 2).toString();
      String accountName = adminRecordTable.getValueAt(row, 3).toString();
      String accountRole = adminRecordTable.getValueAt(row, 4).toString();
      String performBy = adminRecordTable.getValueAt(row, 5).toString();
      String actionDate = adminRecordTable.getValueAt(row, 6).toString();
      String fieldChanged = adminRecordTable.getValueAt(row,7).toString();
      String oldValue = adminRecordTable.getValueAt(row,8).toString();
      String newValue = adminRecordTable.getValueAt(row, 9).toString();

    }
    
    private void loadStaffRecordTable(JTable table, String[] header, List<String[]> rows){
       DefaultTableModel model = new DefaultTableModel(header, 0){
            @Override
            public boolean isCellEditable(int row, int clounn){
                return false;
            }
       };
       table.setModel(model);
       for (String[] row: rows){
       model.addRow(row);
               }
    }
    
    
    private void fileFieldFromFacilitiesSelectedRow(){
      int row = facilitiesRecordTable.getSelectedRow();
      //nothing selected
      if(row == -1){
      selectedRecordID =null;
      return; //stop here, nothing to fill in
      }
      selectedRecordID = facilitiesRecordTable.getValueAt(row, 0).toString();
      String actionType = facilitiesRecordTable.getValueAt(row, 1).toString();
      String targetType = facilitiesRecordTable.getValueAt(row, 2).toString();
      String targetID = facilitiesRecordTable.getValueAt(row, 3).toString();
      String targetName = facilitiesRecordTable.getValueAt(row, 4).toString();
      String performBy = facilitiesRecordTable.getValueAt(row, 5).toString();
      String actionDate = facilitiesRecordTable.getValueAt(row, 6).toString();
      String fieldChanged = facilitiesRecordTable.getValueAt(row,7).toString();
      String oldValue = facilitiesRecordTable.getValueAt(row,8).toString();
      String newValue = facilitiesRecordTable.getValueAt(row, 9).toString();

    }

        private void fileFieldFromInstructorSelectedRow(){
      int row = instructorRecordTable.getSelectedRow();
      //nothing selected
      if(row == -1){
      selectedRecordID =null;
      return; //stop here, nothing to fill in
      }
      selectedRecordID = instructorRecordTable.getValueAt(row, 0).toString();
      String studentID = instructorRecordTable.getValueAt(row, 1).toString();
      String classID = instructorRecordTable.getValueAt(row, 2).toString();
      String instructorID = instructorRecordTable.getValueAt(row, 3).toString();
      String ratingScore = instructorRecordTable.getValueAt(row, 4).toString();
      String feedback = instructorRecordTable.getValueAt(row, 5).toString();
      String ratingDate = instructorRecordTable.getValueAt(row, 5).toString();

    }
        
        private void fileFieldFromAttendanceSelectedRow(){
      int row = attendanceRecordTable.getSelectedRow();
      //nothing selected
      if(row == -1){
      selectedRecordID =null;
      return; //stop here, nothing to fill in
      }
      selectedRecordID = attendanceRecordTable.getValueAt(row, 0).toString();
      String scheID = attendanceRecordTable.getValueAt(row, 1).toString();
      String studentID = attendanceRecordTable.getValueAt(row, 2).toString();
      String status = attendanceRecordTable.getValueAt(row, 3).toString();
      String dateTime = attendanceRecordTable.getValueAt(row, 4).toString();
      String attOffID = attendanceRecordTable.getValueAt(row, 5).toString();

    }
    /**
     * Creates new form StaffOptionDialog
     */
    public StaffOptionDialog(java.awt.Frame parent, boolean modal, String managerID) {
        super(parent, modal);
        initComponents();
        this.logRecordService = new LogRecordService(managerID);
        this.staffRecordService = new StaffRecordService();
                // the table's columns (read-only), replacing NetBeans' placeholder
        DefaultTableModel modelOwnRecord = new DefaultTableModel(
                new String[]{"Record ID", "Action Type","Account ID", "Account Name", "Role", "Date", "Field", "Old Value", "New Value"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        managerRecordTable.setModel(modelOwnRecord);
        managerRecordTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

        
        loadOwnRecordTable(logRecordService.getMyRecords());   // fill it with the active admins
        // when a row is clicked, fill the fields below
        managerRecordTable.getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) return;
            fileFieldFromOwnSelectedRow();
        });
        
        DefaultTableModel modelAdminRecord = new DefaultTableModel(
                new String[]{"Record ID", "Action Type","Account ID", "Account Name", "Role", "Performed by", "Date", "Field", "Old Value", "New Value"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            } 
            
        };
        adminRecordTable.setModel(modelAdminRecord);
        adminRecordTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

        
        loadAdminRecordTable(logRecordService.getAllAdminRecords());   // fill it with the active admins
        // when a row is clicked, fill the fields below
        adminRecordTable.getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) return;
            fileFieldFromAdminSelectedRow();
            
        });
    }
    
    public void getContentPanel(String showCard){
        CardLayout cardLayout = (CardLayout) getContentPane().getLayout();
        cardLayout.show(getContentPane(), showCard);
        
        File facilitiesFile = new File("data", FileMenu.FACILITIESRECORD);
       loadStaffRecordTable(facilitiesRecordTable,
            staffRecordService.getHeader(facilitiesFile),
            staffRecordService.getRows(facilitiesFile));
       
       File instructorFile = new File("data", FileMenu.STUDENTRATE);
       loadStaffRecordTable(instructorRecordTable,
            staffRecordService.getHeader(instructorFile),
            staffRecordService.getRows(instructorFile));
       
       File attendanceFile = new File("data", FileMenu.ATTENDANCE);
       loadStaffRecordTable(attendanceRecordTable,
            staffRecordService.getHeader(attendanceFile),
            staffRecordService.getRows(attendanceFile));   
    }

    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        ownRecordPanel = new javax.swing.JPanel();
        ownRecordBackBut = new javax.swing.JButton();
        ownRecordTitle = new javax.swing.JLabel();
        managerRecordScrollPane = new javax.swing.JScrollPane();
        managerRecordTable = new javax.swing.JTable();
        saerchOwnRecordBut = new javax.swing.JButton();
        searchOwnLabel = new javax.swing.JLabel();
        ownRecordComboBox = new javax.swing.JComboBox<>();
        clearOwnRecordOptionBut = new javax.swing.JButton();
        adminRecordPanel = new javax.swing.JPanel();
        adminRecordBackBut = new javax.swing.JButton();
        adminRecordTitle = new javax.swing.JLabel();
        adminRecordScrollPane = new javax.swing.JScrollPane();
        adminRecordTable = new javax.swing.JTable();
        saerchAdminRecordBut = new javax.swing.JButton();
        searchAdminLabel = new javax.swing.JLabel();
        adminRecordComboBox = new javax.swing.JComboBox<>();
        clearAdminRecordOptionBut = new javax.swing.JButton();
        enterAdminIDTxtField = new javax.swing.JTextField();
        adminsearchLabel = new javax.swing.JLabel();
        instructorRecordPanel = new javax.swing.JPanel();
        instructorRecordBackBut = new javax.swing.JButton();
        instructorRecordTitle = new javax.swing.JLabel();
        instructorRecordScrollPane = new javax.swing.JScrollPane();
        instructorRecordTable = new javax.swing.JTable();
        saerchInstructorRecordBut = new javax.swing.JButton();
        instructorRecordComboBox = new javax.swing.JComboBox<>();
        searchInstructorLabel = new javax.swing.JLabel();
        clearInstructorsRecordOptionBut = new javax.swing.JButton();
        enterInstructorsIDTxtField = new javax.swing.JTextField();
        instructorSearchLabel1 = new javax.swing.JLabel();
        facilitiesRecordPanel = new javax.swing.JPanel();
        facilitiesRecordBackBut = new javax.swing.JButton();
        facilitiesRecordTitle = new javax.swing.JLabel();
        facilitiesRecordScrollPane = new javax.swing.JScrollPane();
        facilitiesRecordTable = new javax.swing.JTable();
        saerchFacilitiesRecordBut = new javax.swing.JButton();
        facilitiesRecordComboBox = new javax.swing.JComboBox<>();
        searchFacilitiesLabel = new javax.swing.JLabel();
        clearFacilitiesRecordOptionBut = new javax.swing.JButton();
        enterFacilitiesIDTxtField = new javax.swing.JTextField();
        facilitiesSearchLabel = new javax.swing.JLabel();
        attendanceRecordPanel = new javax.swing.JPanel();
        attendanceRecordBut = new javax.swing.JButton();
        attendanceRecordTitle = new javax.swing.JLabel();
        attendanceRecordScrollPane = new javax.swing.JScrollPane();
        attendanceRecordTable = new javax.swing.JTable();
        saerchAttendanceRecordBut = new javax.swing.JButton();
        clearAttendanceRecordOptionBut = new javax.swing.JButton();
        enterAttendanceIDTxtField = new javax.swing.JTextField();
        attendanceSearchLabel = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Staff Report System");
        setMinimumSize(new java.awt.Dimension(820, 500));
        getContentPane().setLayout(new java.awt.CardLayout());

        ownRecordPanel.setBackground(new java.awt.Color(102, 153, 255));
        ownRecordPanel.setLayout(new java.awt.GridBagLayout());

        ownRecordBackBut.setText("Back");
        ownRecordBackBut.addActionListener(this::ownRecordBackButActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 10, 0);
        ownRecordPanel.add(ownRecordBackBut, gridBagConstraints);

        ownRecordTitle.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        ownRecordTitle.setText("Manager Own Record");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 10, 0);
        ownRecordPanel.add(ownRecordTitle, gridBagConstraints);

        managerRecordScrollPane.setMaximumSize(new java.awt.Dimension(700, 300));
        managerRecordScrollPane.setMinimumSize(new java.awt.Dimension(700, 300));
        managerRecordScrollPane.setPreferredSize(new java.awt.Dimension(700, 300));

        managerRecordTable.setModel(new javax.swing.table.DefaultTableModel(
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
        managerRecordTable.setMaximumSize(new java.awt.Dimension(1000, 80));
        managerRecordTable.setMinimumSize(new java.awt.Dimension(1000, 80));
        managerRecordScrollPane.setViewportView(managerRecordTable);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 10, 0);
        ownRecordPanel.add(managerRecordScrollPane, gridBagConstraints);

        saerchOwnRecordBut.setText("Search");
        saerchOwnRecordBut.addActionListener(this::saerchOwnRecordButActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 10, 0);
        ownRecordPanel.add(saerchOwnRecordBut, gridBagConstraints);

        searchOwnLabel.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        searchOwnLabel.setText("Search by:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 10, 0);
        ownRecordPanel.add(searchOwnLabel, gridBagConstraints);

        ownRecordComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "ADD", "DELETE", "UPDATE" }));
        ownRecordComboBox.addActionListener(this::ownRecordComboBoxActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 10, 0);
        ownRecordPanel.add(ownRecordComboBox, gridBagConstraints);

        clearOwnRecordOptionBut.setText("Clear Search");
        clearOwnRecordOptionBut.addActionListener(this::clearOwnRecordOptionButActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        ownRecordPanel.add(clearOwnRecordOptionBut, gridBagConstraints);

        getContentPane().add(ownRecordPanel, "option1");

        adminRecordPanel.setBackground(new java.awt.Color(102, 153, 255));
        adminRecordPanel.setLayout(new java.awt.GridBagLayout());

        adminRecordBackBut.setText("Back");
        adminRecordBackBut.addActionListener(this::adminRecordBackButActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        adminRecordPanel.add(adminRecordBackBut, gridBagConstraints);

        adminRecordTitle.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        adminRecordTitle.setText("Search /View Administrator account");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 10, 0);
        adminRecordPanel.add(adminRecordTitle, gridBagConstraints);

        adminRecordScrollPane.setMaximumSize(new java.awt.Dimension(700, 300));
        adminRecordScrollPane.setMinimumSize(new java.awt.Dimension(700, 300));
        adminRecordScrollPane.setPreferredSize(new java.awt.Dimension(700, 300));

        adminRecordTable.setModel(new javax.swing.table.DefaultTableModel(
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
        adminRecordTable.setMaximumSize(new java.awt.Dimension(1000, 80));
        adminRecordTable.setMinimumSize(new java.awt.Dimension(1000, 80));
        adminRecordScrollPane.setViewportView(adminRecordTable);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 10, 0);
        adminRecordPanel.add(adminRecordScrollPane, gridBagConstraints);

        saerchAdminRecordBut.setText("Search");
        saerchAdminRecordBut.addActionListener(this::saerchAdminRecordButActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 10, 0);
        adminRecordPanel.add(saerchAdminRecordBut, gridBagConstraints);

        searchAdminLabel.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        searchAdminLabel.setText("Search by:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 10, 0);
        adminRecordPanel.add(searchAdminLabel, gridBagConstraints);

        adminRecordComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "ALL", "ADD", "DELETE", "UPDATE" }));
        adminRecordComboBox.addActionListener(this::adminRecordComboBoxActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 10, 0);
        adminRecordPanel.add(adminRecordComboBox, gridBagConstraints);

        clearAdminRecordOptionBut.setText("Clear Search");
        clearAdminRecordOptionBut.addActionListener(this::clearAdminRecordOptionButActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 10, 0);
        adminRecordPanel.add(clearAdminRecordOptionBut, gridBagConstraints);

        enterAdminIDTxtField.setMaximumSize(new java.awt.Dimension(100, 22));
        enterAdminIDTxtField.setMinimumSize(new java.awt.Dimension(100, 22));
        enterAdminIDTxtField.setPreferredSize(new java.awt.Dimension(100, 22));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        adminRecordPanel.add(enterAdminIDTxtField, gridBagConstraints);

        adminsearchLabel.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        adminsearchLabel.setText("Enter Admin ID (e,g,.ADM002):");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        adminRecordPanel.add(adminsearchLabel, gridBagConstraints);

        getContentPane().add(adminRecordPanel, "option2");

        instructorRecordPanel.setBackground(new java.awt.Color(102, 153, 255));
        instructorRecordPanel.setLayout(new java.awt.GridBagLayout());

        instructorRecordBackBut.setText("Back");
        instructorRecordBackBut.addActionListener(this::instructorRecordBackButActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 10, 0);
        instructorRecordPanel.add(instructorRecordBackBut, gridBagConstraints);

        instructorRecordTitle.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        instructorRecordTitle.setText("View / Search Instructor Record");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 10, 0);
        instructorRecordPanel.add(instructorRecordTitle, gridBagConstraints);

        instructorRecordScrollPane.setMaximumSize(new java.awt.Dimension(700, 300));
        instructorRecordScrollPane.setMinimumSize(new java.awt.Dimension(700, 300));
        instructorRecordScrollPane.setPreferredSize(new java.awt.Dimension(700, 300));

        instructorRecordTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        instructorRecordTable.setMaximumSize(new java.awt.Dimension(1000, 80));
        instructorRecordTable.setMinimumSize(new java.awt.Dimension(1000, 80));
        instructorRecordScrollPane.setViewportView(instructorRecordTable);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 10, 0);
        instructorRecordPanel.add(instructorRecordScrollPane, gridBagConstraints);

        saerchInstructorRecordBut.setText("Search");
        saerchInstructorRecordBut.addActionListener(this::saerchInstructorRecordButActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 10, 0);
        instructorRecordPanel.add(saerchInstructorRecordBut, gridBagConstraints);

        instructorRecordComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "ALL", "5", "4", "3", "2", "1" }));
        instructorRecordComboBox.addActionListener(this::instructorRecordComboBoxActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 10, 0);
        instructorRecordPanel.add(instructorRecordComboBox, gridBagConstraints);

        searchInstructorLabel.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        searchInstructorLabel.setText("Search by:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 10, 0);
        instructorRecordPanel.add(searchInstructorLabel, gridBagConstraints);

        clearInstructorsRecordOptionBut.setText("Clear Search");
        clearInstructorsRecordOptionBut.addActionListener(this::clearInstructorsRecordOptionButActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 10, 0);
        instructorRecordPanel.add(clearInstructorsRecordOptionBut, gridBagConstraints);

        enterInstructorsIDTxtField.setMaximumSize(new java.awt.Dimension(100, 22));
        enterInstructorsIDTxtField.setMinimumSize(new java.awt.Dimension(100, 22));
        enterInstructorsIDTxtField.setPreferredSize(new java.awt.Dimension(100, 22));
        enterInstructorsIDTxtField.addActionListener(this::enterInstructorsIDTxtFieldActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        instructorRecordPanel.add(enterInstructorsIDTxtField, gridBagConstraints);

        instructorSearchLabel1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        instructorSearchLabel1.setText("Enter Facilities ID (e,g,.FAC002):");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        instructorRecordPanel.add(instructorSearchLabel1, gridBagConstraints);

        getContentPane().add(instructorRecordPanel, "option3");

        facilitiesRecordPanel.setBackground(new java.awt.Color(102, 153, 255));
        facilitiesRecordPanel.setLayout(new java.awt.GridBagLayout());

        facilitiesRecordBackBut.setText("Back");
        facilitiesRecordBackBut.addActionListener(this::facilitiesRecordBackButActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        facilitiesRecordPanel.add(facilitiesRecordBackBut, gridBagConstraints);

        facilitiesRecordTitle.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        facilitiesRecordTitle.setText("Search /View  facilities report");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 10, 0);
        facilitiesRecordPanel.add(facilitiesRecordTitle, gridBagConstraints);

        facilitiesRecordScrollPane.setMaximumSize(new java.awt.Dimension(700, 300));
        facilitiesRecordScrollPane.setMinimumSize(new java.awt.Dimension(700, 300));
        facilitiesRecordScrollPane.setPreferredSize(new java.awt.Dimension(700, 300));

        facilitiesRecordTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        facilitiesRecordTable.setMaximumSize(new java.awt.Dimension(1000, 80));
        facilitiesRecordTable.setMinimumSize(new java.awt.Dimension(1000, 80));
        facilitiesRecordScrollPane.setViewportView(facilitiesRecordTable);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 10, 0);
        facilitiesRecordPanel.add(facilitiesRecordScrollPane, gridBagConstraints);

        saerchFacilitiesRecordBut.setText("Search");
        saerchFacilitiesRecordBut.addActionListener(this::saerchFacilitiesRecordButActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 10, 0);
        facilitiesRecordPanel.add(saerchFacilitiesRecordBut, gridBagConstraints);

        facilitiesRecordComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "ALL", "ADD", "DELETE", "UPDATE" }));
        facilitiesRecordComboBox.addActionListener(this::facilitiesRecordComboBoxActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 10, 0);
        facilitiesRecordPanel.add(facilitiesRecordComboBox, gridBagConstraints);

        searchFacilitiesLabel.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        searchFacilitiesLabel.setText("Search by:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 10, 0);
        facilitiesRecordPanel.add(searchFacilitiesLabel, gridBagConstraints);

        clearFacilitiesRecordOptionBut.setText("Clear Search");
        clearFacilitiesRecordOptionBut.addActionListener(this::clearFacilitiesRecordOptionButActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 10, 0);
        facilitiesRecordPanel.add(clearFacilitiesRecordOptionBut, gridBagConstraints);

        enterFacilitiesIDTxtField.setMaximumSize(new java.awt.Dimension(100, 22));
        enterFacilitiesIDTxtField.setMinimumSize(new java.awt.Dimension(100, 22));
        enterFacilitiesIDTxtField.setPreferredSize(new java.awt.Dimension(100, 22));
        enterFacilitiesIDTxtField.addActionListener(this::enterFacilitiesIDTxtFieldActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        facilitiesRecordPanel.add(enterFacilitiesIDTxtField, gridBagConstraints);

        facilitiesSearchLabel.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        facilitiesSearchLabel.setText("Enter Facilities ID (e,g,.FAC002):");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        facilitiesRecordPanel.add(facilitiesSearchLabel, gridBagConstraints);

        getContentPane().add(facilitiesRecordPanel, "option4");

        attendanceRecordPanel.setBackground(new java.awt.Color(102, 153, 255));
        attendanceRecordPanel.setLayout(new java.awt.GridBagLayout());

        attendanceRecordBut.setText("Back");
        attendanceRecordBut.addActionListener(this::attendanceRecordButActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        attendanceRecordPanel.add(attendanceRecordBut, gridBagConstraints);

        attendanceRecordTitle.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        attendanceRecordTitle.setText("View/ Search AttendanceRecord");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        attendanceRecordPanel.add(attendanceRecordTitle, gridBagConstraints);

        attendanceRecordScrollPane.setMaximumSize(new java.awt.Dimension(700, 300));
        attendanceRecordScrollPane.setMinimumSize(new java.awt.Dimension(700, 300));
        attendanceRecordScrollPane.setPreferredSize(new java.awt.Dimension(700, 300));

        attendanceRecordTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        attendanceRecordTable.setMaximumSize(new java.awt.Dimension(1000, 80));
        attendanceRecordTable.setMinimumSize(new java.awt.Dimension(1000, 80));
        attendanceRecordScrollPane.setViewportView(attendanceRecordTable);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 10, 0);
        attendanceRecordPanel.add(attendanceRecordScrollPane, gridBagConstraints);

        saerchAttendanceRecordBut.setText("Search");
        saerchAttendanceRecordBut.addActionListener(this::saerchAttendanceRecordButActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 10, 0);
        attendanceRecordPanel.add(saerchAttendanceRecordBut, gridBagConstraints);

        clearAttendanceRecordOptionBut.setText("Clear Search");
        clearAttendanceRecordOptionBut.addActionListener(this::clearAttendanceRecordOptionButActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 10, 0);
        attendanceRecordPanel.add(clearAttendanceRecordOptionBut, gridBagConstraints);

        enterAttendanceIDTxtField.setMaximumSize(new java.awt.Dimension(100, 22));
        enterAttendanceIDTxtField.setMinimumSize(new java.awt.Dimension(100, 22));
        enterAttendanceIDTxtField.setPreferredSize(new java.awt.Dimension(100, 22));
        enterAttendanceIDTxtField.addActionListener(this::enterAttendanceIDTxtFieldActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        attendanceRecordPanel.add(enterAttendanceIDTxtField, gridBagConstraints);

        attendanceSearchLabel.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        attendanceSearchLabel.setText("Enter Attendance ID (e,g,.ATT002):");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        attendanceRecordPanel.add(attendanceSearchLabel, gridBagConstraints);

        getContentPane().add(attendanceRecordPanel, "option5");

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void adminRecordBackButActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_adminRecordBackButActionPerformed
        dispose();
    }//GEN-LAST:event_adminRecordBackButActionPerformed

    private void facilitiesRecordBackButActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_facilitiesRecordBackButActionPerformed
        dispose();
    }//GEN-LAST:event_facilitiesRecordBackButActionPerformed

    private void attendanceRecordButActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_attendanceRecordButActionPerformed
        dispose();
    }//GEN-LAST:event_attendanceRecordButActionPerformed

    private void ownRecordBackButActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ownRecordBackButActionPerformed
        dispose();
    }//GEN-LAST:event_ownRecordBackButActionPerformed

    private void instructorRecordBackButActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_instructorRecordBackButActionPerformed
        dispose();
    }//GEN-LAST:event_instructorRecordBackButActionPerformed

    private void ownRecordComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ownRecordComboBoxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ownRecordComboBoxActionPerformed

    private void saerchOwnRecordButActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saerchOwnRecordButActionPerformed
        try{
            String option = ownRecordComboBox.getSelectedItem().toString();
            List<LogRecord> results;
            
            switch (option) {
                case "ADD":
                    results = logRecordService.searchMyRecords(option);
                    break;
                case "DELETE":
                    results =logRecordService.searchMyRecords(option);
                    break;
                case "UPDATE":
                    results = logRecordService.searchMyRecords(option);
                    break;
                default:
                    // DISPLAY ALL
                    results = logRecordService.getMyRecords();
                    break;
            }
            loadOwnRecordTable(results);
            if(results.isEmpty()){
            JOptionPane.showMessageDialog(this, "No records found.");
                    }
        }catch(RuntimeException e){
     JOptionPane.showMessageDialog(this, e.getMessage(), "Invalid input", JOptionPane.ERROR_MESSAGE);
     }
    }//GEN-LAST:event_saerchOwnRecordButActionPerformed

    private void clearOwnRecordOptionButActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearOwnRecordOptionButActionPerformed
            ownRecordComboBox.setSelectedIndex(0);
            List<LogRecord> results;
            results = logRecordService.getMyRecords();   // 1. get the records
            loadOwnRecordTable(results);                 // 2. show them in the table
    }//GEN-LAST:event_clearOwnRecordOptionButActionPerformed

    private void saerchAdminRecordButActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saerchAdminRecordButActionPerformed
        try{
            String inputID = enterAdminIDTxtField.getText().trim();
            String id = null;
            if (!inputID.isEmpty()){
               id = InputHelper.checkID(inputID, "ADM");
            }
            
            String option = adminRecordComboBox.getSelectedItem().toString();
            String action = null;
            if(!option.equals("ALL")){
             action = option;
            }
          
            List <LogRecord> results = logRecordService.searchAdminRecords(id, action);
            
            loadAdminRecordTable(results);
            if(results.isEmpty()){
            JOptionPane.showMessageDialog(this, "No records found.");
                    }
        }catch(RuntimeException e){
     JOptionPane.showMessageDialog(this, e.getMessage(), "Invalid input", JOptionPane.ERROR_MESSAGE);
     }
    }//GEN-LAST:event_saerchAdminRecordButActionPerformed

    private void adminRecordComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_adminRecordComboBoxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_adminRecordComboBoxActionPerformed

    private void clearAdminRecordOptionButActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearAdminRecordOptionButActionPerformed
        adminRecordComboBox.setSelectedIndex(0);
        enterAdminIDTxtField.setText("");
            List<LogRecord> results;
            results = logRecordService.getAllAdminRecords();   // 1. get the records
            loadAdminRecordTable(results);  
    }//GEN-LAST:event_clearAdminRecordOptionButActionPerformed

    private void saerchFacilitiesRecordButActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saerchFacilitiesRecordButActionPerformed
        
        try{
            File facilitiesFile = new File("data", FileMenu.FACILITIESRECORD);
            String inputID = enterFacilitiesIDTxtField.getText().trim();
            String id = null;
            if (!inputID.isEmpty()){
               id = InputHelper.checkID(inputID, "FAC");
            }
            
            String option = facilitiesRecordComboBox.getSelectedItem().toString();
            String action = null;
            if(!option.equals("ALL")){
             action = option;
            }
          
            List <String[]> results = staffRecordService.searchRows(facilitiesFile, "performedBy", id, "actionType", action);
            
            loadStaffRecordTable(facilitiesRecordTable, staffRecordService.getHeader(facilitiesFile), results);
            if(results.isEmpty()){
            JOptionPane.showMessageDialog(this, "No records found.");
                    }
        }catch(RuntimeException e){
     JOptionPane.showMessageDialog(this, e.getMessage(), "Invalid input", JOptionPane.ERROR_MESSAGE);
     }
    }//GEN-LAST:event_saerchFacilitiesRecordButActionPerformed

    private void facilitiesRecordComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_facilitiesRecordComboBoxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_facilitiesRecordComboBoxActionPerformed

    private void clearFacilitiesRecordOptionButActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearFacilitiesRecordOptionButActionPerformed
        File facilitiesFile = new File("data", FileMenu.FACILITIESRECORD);
        facilitiesRecordComboBox.setSelectedIndex(0);
        enterFacilitiesIDTxtField.setText("");
        List <String[]> results;
        results = staffRecordService.getRows(facilitiesFile);   // 1. get the records
        loadStaffRecordTable(facilitiesRecordTable,staffRecordService.getHeader(facilitiesFile),results);  
    }//GEN-LAST:event_clearFacilitiesRecordOptionButActionPerformed

    private void enterFacilitiesIDTxtFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_enterFacilitiesIDTxtFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_enterFacilitiesIDTxtFieldActionPerformed

    private void saerchAttendanceRecordButActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saerchAttendanceRecordButActionPerformed
        try{
            File attendanceFile = new File("data", FileMenu.ATTENDANCE);
            String inputID = enterAttendanceIDTxtField.getText().trim();
            String id = null;
            if (!inputID.isEmpty()){
               id = InputHelper.checkID(inputID, "ATT");
            }
          
            List <String[]> results = staffRecordService.searchRows(attendanceFile, "attOffID", id, "attOffID", null);
            
            loadStaffRecordTable(attendanceRecordTable, staffRecordService.getHeader(attendanceFile), results);
            if(results.isEmpty()){
            JOptionPane.showMessageDialog(this, "No records found.");
                    }
        }catch(RuntimeException e){
     JOptionPane.showMessageDialog(this, e.getMessage(), "Invalid input", JOptionPane.ERROR_MESSAGE);
     }
    }//GEN-LAST:event_saerchAttendanceRecordButActionPerformed

    private void clearAttendanceRecordOptionButActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearAttendanceRecordOptionButActionPerformed
        File attendanceFile = new File("data", FileMenu.ATTENDANCE);
        List <String[]> results;
        results = staffRecordService.getRows(attendanceFile);   // 1. get the records
        loadStaffRecordTable(attendanceRecordTable,staffRecordService.getHeader(attendanceFile),results);
    }//GEN-LAST:event_clearAttendanceRecordOptionButActionPerformed

    private void enterAttendanceIDTxtFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_enterAttendanceIDTxtFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_enterAttendanceIDTxtFieldActionPerformed

    private void saerchInstructorRecordButActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saerchInstructorRecordButActionPerformed
       try{
            File instructorFile = new File("data", FileMenu.STUDENTRATE);
            String inputID = enterInstructorsIDTxtField.getText().trim();
            String id = null;
            if (!inputID.isEmpty()){
               id = InputHelper.checkID(inputID, "INS");
            }
            
            String option = instructorRecordComboBox.getSelectedItem().toString();
            String action = null;
            if(!option.equals("ALL")){
             action = option;
            }
          
            List <String[]> results = staffRecordService.searchRows(instructorFile, "instructorID", id, "ratingScore", action);
            
            loadStaffRecordTable(instructorRecordTable, staffRecordService.getHeader(instructorFile), results);
            if(results.isEmpty()){
            JOptionPane.showMessageDialog(this, "No records found.");
                    }
        }catch(RuntimeException e){
     JOptionPane.showMessageDialog(this, e.getMessage(), "Invalid input", JOptionPane.ERROR_MESSAGE);
     }
    }//GEN-LAST:event_saerchInstructorRecordButActionPerformed

    private void instructorRecordComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_instructorRecordComboBoxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_instructorRecordComboBoxActionPerformed

    private void clearInstructorsRecordOptionButActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearInstructorsRecordOptionButActionPerformed
        File instructorFile = new File("data", FileMenu.STUDENTRATE);
        instructorRecordComboBox.setSelectedIndex(0);
        enterInstructorsIDTxtField.setText("");
        List <String[]> results;
        results = staffRecordService.getRows(instructorFile);   // 1. get the records
        loadStaffRecordTable(instructorRecordTable,staffRecordService.getHeader(instructorFile),results);  
    }//GEN-LAST:event_clearInstructorsRecordOptionButActionPerformed

    private void enterInstructorsIDTxtFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_enterInstructorsIDTxtFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_enterInstructorsIDTxtFieldActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton adminRecordBackBut;
    private javax.swing.JComboBox<String> adminRecordComboBox;
    private javax.swing.JPanel adminRecordPanel;
    private javax.swing.JScrollPane adminRecordScrollPane;
    private javax.swing.JTable adminRecordTable;
    private javax.swing.JLabel adminRecordTitle;
    private javax.swing.JLabel adminsearchLabel;
    private javax.swing.JButton attendanceRecordBut;
    private javax.swing.JPanel attendanceRecordPanel;
    private javax.swing.JScrollPane attendanceRecordScrollPane;
    private javax.swing.JTable attendanceRecordTable;
    private javax.swing.JLabel attendanceRecordTitle;
    private javax.swing.JLabel attendanceSearchLabel;
    private javax.swing.JButton clearAdminRecordOptionBut;
    private javax.swing.JButton clearAttendanceRecordOptionBut;
    private javax.swing.JButton clearFacilitiesRecordOptionBut;
    private javax.swing.JButton clearInstructorsRecordOptionBut;
    private javax.swing.JButton clearOwnRecordOptionBut;
    private javax.swing.JTextField enterAdminIDTxtField;
    private javax.swing.JTextField enterAttendanceIDTxtField;
    private javax.swing.JTextField enterFacilitiesIDTxtField;
    private javax.swing.JTextField enterInstructorsIDTxtField;
    private javax.swing.JButton facilitiesRecordBackBut;
    private javax.swing.JComboBox<String> facilitiesRecordComboBox;
    private javax.swing.JPanel facilitiesRecordPanel;
    private javax.swing.JScrollPane facilitiesRecordScrollPane;
    private javax.swing.JTable facilitiesRecordTable;
    private javax.swing.JLabel facilitiesRecordTitle;
    private javax.swing.JLabel facilitiesSearchLabel;
    private javax.swing.JButton instructorRecordBackBut;
    private javax.swing.JComboBox<String> instructorRecordComboBox;
    private javax.swing.JPanel instructorRecordPanel;
    private javax.swing.JScrollPane instructorRecordScrollPane;
    private javax.swing.JTable instructorRecordTable;
    private javax.swing.JLabel instructorRecordTitle;
    private javax.swing.JLabel instructorSearchLabel1;
    private javax.swing.JScrollPane managerRecordScrollPane;
    private javax.swing.JTable managerRecordTable;
    private javax.swing.JButton ownRecordBackBut;
    private javax.swing.JComboBox<String> ownRecordComboBox;
    private javax.swing.JPanel ownRecordPanel;
    private javax.swing.JLabel ownRecordTitle;
    private javax.swing.JButton saerchAdminRecordBut;
    private javax.swing.JButton saerchAttendanceRecordBut;
    private javax.swing.JButton saerchFacilitiesRecordBut;
    private javax.swing.JButton saerchInstructorRecordBut;
    private javax.swing.JButton saerchOwnRecordBut;
    private javax.swing.JLabel searchAdminLabel;
    private javax.swing.JLabel searchFacilitiesLabel;
    private javax.swing.JLabel searchInstructorLabel;
    private javax.swing.JLabel searchOwnLabel;
    // End of variables declaration//GEN-END:variables
}
