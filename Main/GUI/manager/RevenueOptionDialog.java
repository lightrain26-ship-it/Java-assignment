package GUI.manager;

import java.awt.CardLayout;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.Map;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.general.DefaultPieDataset;
import org.jfree.data.category.DefaultCategoryDataset;

import system.manager.RevenueService;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */

/**
 *
 * @author User
 */
public class RevenueOptionDialog extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(RevenueOptionDialog.class.getName());
    private final RevenueService revenueService;
    /**
     * Creates new form revenueOptionDialog
     */
    public RevenueOptionDialog(java.awt.Frame parent, boolean modal, LocalDate from, LocalDate to) {
        super(parent, modal);
        initComponents();
        this.revenueService = new RevenueService();
        showMonthChart(from, to);
        showClassChart(from, to);
        showStudentChart(from, to);
        showBookingChart(from, to);
        showMethodChart(from, to);
        showMonthClassTable(from, to);
        pack();//use to make sure size can fit into window
    }
    
    private void loadMapTable(JTable table, String[] header, Map<?, ?> map){// Map<?,?> means a map with any key and value Types
        DefaultTableModel model = new DefaultTableModel(header, 0){
            @Override
            public boolean isCellEditable(int row, int clounn){
                return false;
            }
       };
       table.setModel(model);
       for (Map.Entry<?, ?>e : map.entrySet()){
       model.addRow(new Object[]{e.getKey(), e.getValue()});
               }
    }
    //month chart
    private void showMonthChart(LocalDate from, LocalDate to){
        Map<YearMonth, Double> results = revenueService.getRevenueByMonth(from, to);
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        for (Map.Entry<YearMonth, Double> e : results.entrySet()){
           dataset.addValue(e.getValue(), "Revenue", e.getKey().toString());
        }
        JFreeChart chart = ChartFactory.createBarChart("Revenue by Month", "Month", "Revenue (RM)", dataset);
        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new java.awt.Dimension(500, 300));
        byMonthPanel.add(chartPanel, new java.awt.GridBagConstraints());
        loadMapTable(monthTable, new String[]{"Month","Revenue (RM)"}, results);
    }
    //class chart
    private void showClassChart(LocalDate from, LocalDate to){
        Map<String, Double> results = revenueService.getRevenueByClass(from, to);
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        for (Map.Entry<String, Double> e : results.entrySet()){
           dataset.addValue(e.getValue(), "Revenue", e.getKey());
        }
        JFreeChart chart = ChartFactory.createBarChart("Revenue by Class", "Class", "Revenue (RM)", dataset);
        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new java.awt.Dimension(500, 300));
        byClassPanel.add(chartPanel, new java.awt.GridBagConstraints());
        loadMapTable(classTable, new String[]{"Class","Revenue (RM)"}, results);
    }
    //student chart
    private void showStudentChart(LocalDate from, LocalDate to){
        Map<String, Integer> results = revenueService.getStudentCountByClass(from, to);
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        for (Map.Entry<String, Integer> e : results.entrySet()){
           dataset.addValue(e.getValue(), "Students", e.getKey());
        }
        JFreeChart chart = ChartFactory.createBarChart("Students per Class", "Class", "Students", dataset);
        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new java.awt.Dimension(500, 300));
        studentsPanel.add(chartPanel, new java.awt.GridBagConstraints());
        loadMapTable(studentTable, new String[]{"Class","Students"}, results);
    }
    //booking pie chart
    private void showBookingChart(LocalDate from, LocalDate to){
        Map<String, Integer> results = revenueService.getBookingStatusCount(from, to);
        DefaultPieDataset<String> dataset = new DefaultPieDataset<>();
        for (Map.Entry<String, Integer> e : results.entrySet()){
           dataset.setValue(e.getKey(), e.getValue().doubleValue());
        }
        JFreeChart chart = ChartFactory.createPieChart("Booking Status", dataset);
        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new java.awt.Dimension(500, 300));
        bookingPanel.add(chartPanel, new java.awt.GridBagConstraints());
        loadMapTable(bookingTable, new String[]{"Status","Bookings"}, results);
    }
    //payment method pie chart
    private void showMethodChart(LocalDate from, LocalDate to){
        Map<String, Double> results = revenueService.getRevenueByMethod(from, to);
        DefaultPieDataset<String> dataset = new DefaultPieDataset<>();
        for (Map.Entry<String, Double> e : results.entrySet()){
           dataset.setValue(e.getKey(), e.getValue());
        }
        JFreeChart chart = ChartFactory.createPieChart("Revenue by Payment Method", dataset);
        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new java.awt.Dimension(500, 300));
        methodPanel.add(chartPanel, new java.awt.GridBagConstraints());
        loadMapTable(methodTable, new String[]{"Method","Revenue (RM)"}, results);
    }
    
    private void showMonthClassTable(LocalDate from, LocalDate to){
       Map<YearMonth, Map<String, Double>> results = revenueService.getRevenueByMonthClass(from, to);
       DefaultTableModel model = new DefaultTableModel(
       new String[]{"Month", "Class", "Revenue (RM)"}, 0){
       @Override
       public boolean isCellEditable(int row, int column){
       return false;
       }
       };
       monthClassTable.setModel(model);
       for(Map.Entry<YearMonth, Map<String, Double>> m : results.entrySet()){
       for(Map.Entry<String, Double> c: m.getValue().entrySet()){
       model.addRow(new Object[]{m.getKey(), c.getKey(), c.getValue()});
       }
       }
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

        revenueMainTabbedPane = new javax.swing.JTabbedPane();
        byMonthPanel = new javax.swing.JPanel();
        monthScrollPane = new javax.swing.JScrollPane();
        monthTable = new javax.swing.JTable();
        byClassPanel = new javax.swing.JPanel();
        classScrollPane = new javax.swing.JScrollPane();
        classTable = new javax.swing.JTable();
        monthClassPanel = new javax.swing.JPanel();
        monthClassScrollPane = new javax.swing.JScrollPane();
        monthClassTable = new javax.swing.JTable();
        bookingPanel = new javax.swing.JPanel();
        bookingScrollPane = new javax.swing.JScrollPane();
        bookingTable = new javax.swing.JTable();
        methodPanel = new javax.swing.JPanel();
        methodScrollPane = new javax.swing.JScrollPane();
        methodTable = new javax.swing.JTable();
        studentsPanel = new javax.swing.JPanel();
        studentScrollPane = new javax.swing.JScrollPane();
        studentTable = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Revenue Report");

        revenueMainTabbedPane.setTabPlacement(javax.swing.JTabbedPane.RIGHT);
        revenueMainTabbedPane.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        byMonthPanel.setBackground(new java.awt.Color(102, 153, 255));
        byMonthPanel.setMaximumSize(new java.awt.Dimension(452, 402));
        byMonthPanel.setMinimumSize(new java.awt.Dimension(452, 402));
        byMonthPanel.setLayout(new java.awt.GridBagLayout());

        monthScrollPane.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        monthScrollPane.setMaximumSize(new java.awt.Dimension(16, 16));

        monthTable.setModel(new javax.swing.table.DefaultTableModel(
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
        monthTable.setMaximumSize(new java.awt.Dimension(60, 80));
        monthTable.setMinimumSize(new java.awt.Dimension(30, 10));
        monthScrollPane.setViewportView(monthTable);

        byMonthPanel.add(monthScrollPane, new java.awt.GridBagConstraints());

        revenueMainTabbedPane.addTab("By Month", byMonthPanel);

        byClassPanel.setBackground(new java.awt.Color(102, 153, 255));
        byClassPanel.setMaximumSize(new java.awt.Dimension(452, 402));
        byClassPanel.setMinimumSize(new java.awt.Dimension(452, 402));
        byClassPanel.setLayout(new java.awt.GridBagLayout());

        classTable.setModel(new javax.swing.table.DefaultTableModel(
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
        classScrollPane.setViewportView(classTable);

        byClassPanel.add(classScrollPane, new java.awt.GridBagConstraints());

        revenueMainTabbedPane.addTab("By Class", byClassPanel);

        monthClassPanel.setBackground(new java.awt.Color(102, 153, 255));
        monthClassPanel.setMaximumSize(new java.awt.Dimension(452, 402));
        monthClassPanel.setMinimumSize(new java.awt.Dimension(452, 402));
        monthClassPanel.setLayout(new java.awt.GridBagLayout());

        monthClassTable.setModel(new javax.swing.table.DefaultTableModel(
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
        monthClassScrollPane.setViewportView(monthClassTable);

        monthClassPanel.add(monthClassScrollPane, new java.awt.GridBagConstraints());

        revenueMainTabbedPane.addTab("Month x Class", monthClassPanel);

        bookingPanel.setBackground(new java.awt.Color(102, 153, 255));
        bookingPanel.setMaximumSize(new java.awt.Dimension(452, 402));
        bookingPanel.setMinimumSize(new java.awt.Dimension(452, 402));
        bookingPanel.setLayout(new java.awt.GridBagLayout());

        bookingTable.setModel(new javax.swing.table.DefaultTableModel(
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
        bookingScrollPane.setViewportView(bookingTable);

        bookingPanel.add(bookingScrollPane, new java.awt.GridBagConstraints());

        revenueMainTabbedPane.addTab("Bookings", bookingPanel);

        methodPanel.setBackground(new java.awt.Color(102, 153, 255));
        methodPanel.setMaximumSize(new java.awt.Dimension(452, 402));
        methodPanel.setMinimumSize(new java.awt.Dimension(452, 402));
        methodPanel.setLayout(new java.awt.GridBagLayout());

        methodTable.setModel(new javax.swing.table.DefaultTableModel(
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
        methodScrollPane.setViewportView(methodTable);

        methodPanel.add(methodScrollPane, new java.awt.GridBagConstraints());

        revenueMainTabbedPane.addTab("Payment Method", methodPanel);

        studentsPanel.setBackground(new java.awt.Color(102, 153, 255));
        studentsPanel.setMaximumSize(new java.awt.Dimension(452, 402));
        studentsPanel.setMinimumSize(new java.awt.Dimension(452, 402));
        studentsPanel.setLayout(new java.awt.GridBagLayout());

        studentScrollPane.setMaximumSize(new java.awt.Dimension(15, 16));

        studentTable.setModel(new javax.swing.table.DefaultTableModel(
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
        studentScrollPane.setViewportView(studentTable);

        studentsPanel.add(studentScrollPane, new java.awt.GridBagConstraints());

        revenueMainTabbedPane.addTab("Students", studentsPanel);

        getContentPane().add(revenueMainTabbedPane, java.awt.BorderLayout.LINE_END);

        pack();
    }// </editor-fold>//GEN-END:initComponents



    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel bookingPanel;
    private javax.swing.JScrollPane bookingScrollPane;
    private javax.swing.JTable bookingTable;
    private javax.swing.JPanel byClassPanel;
    private javax.swing.JPanel byMonthPanel;
    private javax.swing.JScrollPane classScrollPane;
    private javax.swing.JTable classTable;
    private javax.swing.JPanel methodPanel;
    private javax.swing.JScrollPane methodScrollPane;
    private javax.swing.JTable methodTable;
    private javax.swing.JPanel monthClassPanel;
    private javax.swing.JScrollPane monthClassScrollPane;
    private javax.swing.JTable monthClassTable;
    private javax.swing.JScrollPane monthScrollPane;
    private javax.swing.JTable monthTable;
    private javax.swing.JTabbedPane revenueMainTabbedPane;
    private javax.swing.JScrollPane studentScrollPane;
    private javax.swing.JTable studentTable;
    private javax.swing.JPanel studentsPanel;
    // End of variables declaration//GEN-END:variables
}
