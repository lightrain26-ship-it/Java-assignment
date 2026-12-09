package GUI.instructor;

import system.instructor.ViewInstructorRating;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ViewInstructorRatingFrame extends JFrame {

    private final String instructorID;
    private final ViewInstructorRating ratingSystem;

    private JTable ratingTable;
    private DefaultTableModel tableModel;

    private JTextField searchField;
    private JComboBox<String> scoreFilter;

    private JLabel nameLabel;
    private JLabel averageLabel;
    private JLabel totalLabel;

    public ViewInstructorRatingFrame(String instructorID) {

        if (instructorID == null ||
                !instructorID.matches("INS\\d{3}")) {

            throw new IllegalArgumentException("Invalid instructor ID.");
        }

        this.instructorID = instructorID;
        this.ratingSystem = new ViewInstructorRating(instructorID);

        initializeFrame();
        loadInstructorDetails();
        loadRatings();
    }

    // INITIALIZE FRAME

    private void initializeFrame() {

        setTitle("SDAMS - View Instructor Rating");
        setSize(950, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 25, 20, 25)
        );

        // TOP PANEL

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(0, 0, 102));
        topPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 20, 15, 20)
        );

        JLabel titleLabel = new JLabel("Instructor Rating");
        titleLabel.setFont(new Font("Bahnschrift", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);

        nameLabel = new JLabel("Instructor");
        nameLabel.setFont(new Font("Bahnschrift", Font.PLAIN, 14));
        nameLabel.setForeground(Color.WHITE);

        topPanel.add(titleLabel, BorderLayout.WEST);
        topPanel.add(nameLabel, BorderLayout.EAST);

        // SUMMARY PANEL

        JPanel summaryPanel = new JPanel(new GridLayout(1, 2, 15, 0));
        summaryPanel.setBackground(Color.WHITE);

        averageLabel = new JLabel("Average Rating: 0.00 / 5");
        totalLabel = new JLabel("Total Ratings: 0");

        averageLabel.setFont(new Font("Bahnschrift", Font.BOLD, 18));
        totalLabel.setFont(new Font("Bahnschrift", Font.BOLD, 18));

        averageLabel.setBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY)
        );

        totalLabel.setBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY)
        );

        averageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        totalLabel.setHorizontalAlignment(SwingConstants.CENTER);

        summaryPanel.add(averageLabel);
        summaryPanel.add(totalLabel);

        // SEARCH AND FILTER PANEL

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.setBackground(Color.WHITE);

        JLabel searchLabel = new JLabel("Search:");
        searchField = new JTextField(20);

        JButton searchButton = new JButton("Search");
        JButton resetButton = new JButton("Reset");

        JLabel filterLabel = new JLabel("Filter by Rating:");

        scoreFilter = new JComboBox<>(
                new String[]{"All", "1", "2", "3", "4", "5"}
        );

        searchButton.addActionListener(e -> loadRatings());
        resetButton.addActionListener(e -> resetSearch());

        scoreFilter.addActionListener(e -> loadRatings());

        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(filterLabel);
        searchPanel.add(scoreFilter);
        searchPanel.add(resetButton);

        // TABLE

        String[] columns = {
            "Rating ID",
            "Booking ID",
            "Student ID",
            "Class ID",
            "Score",
            "Feedback",
            "Rating Date"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        ratingTable = new JTable(tableModel);

        ratingTable.setRowHeight(35);
        ratingTable.setFont(new Font("Arial", Font.PLAIN, 12));
        ratingTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 12)
        );

        ratingTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        ratingTable.getColumnModel().getColumn(0).setPreferredWidth(90);
        ratingTable.getColumnModel().getColumn(1).setPreferredWidth(100);
        ratingTable.getColumnModel().getColumn(2).setPreferredWidth(100);
        ratingTable.getColumnModel().getColumn(3).setPreferredWidth(100);
        ratingTable.getColumnModel().getColumn(4).setPreferredWidth(60);
        ratingTable.getColumnModel().getColumn(5).setPreferredWidth(300);
        ratingTable.getColumnModel().getColumn(6).setPreferredWidth(110);

        JScrollPane scrollPane = new JScrollPane(ratingTable);

        // BOTTOM PANEL

        JPanel bottomPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        bottomPanel.setBackground(Color.WHITE);

        JButton backButton = new JButton("Go Back");

        backButton.setPreferredSize(new Dimension(110, 35));

        backButton.addActionListener(e -> goBack());

        bottomPanel.add(backButton);

        // COMBINE PANELS

        JPanel centerPanel = new JPanel(new BorderLayout(10, 15));
        centerPanel.setBackground(Color.WHITE);

        centerPanel.add(summaryPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        JPanel bottomContainer = new JPanel(new BorderLayout());
        bottomContainer.setBackground(Color.WHITE);
        bottomContainer.add(searchPanel, BorderLayout.NORTH);
        bottomContainer.add(bottomPanel, BorderLayout.SOUTH);

        mainPanel.add(bottomContainer, BorderLayout.SOUTH);

        add(mainPanel);
    }

    // LOAD INSTRUCTOR DETAILS

    private void loadInstructorDetails() {

        try {

            java.io.File instructorFile =
                    new java.io.File("data", "instructor.txt");

            List<String[]> instructors =
                    system.util.CRUD.readFile(instructorFile);

            for (int i = 1; i < instructors.size(); i++) {

                String[] row = instructors.get(i);

                if (row.length >= 4 &&
                        row[0].equals(instructorID)) {

                    nameLabel.setText(
                            row[3] + " (" + instructorID + ")"
                    );

                    break;
                }
            }

        } catch (Exception e) {

            nameLabel.setText("Instructor ID: " + instructorID);
        }
    }

    // LOAD RATINGS

    private void loadRatings() {

        tableModel.setRowCount(0);

        try {

            String keyword =
                    searchField.getText().trim();

            String selectedScore =
                    (String) scoreFilter.getSelectedItem();

            List<String[]> ratings;

            // SEARCH RATINGS

            if (keyword.isEmpty()) {

                ratings = ratingSystem.viewRatings();

            } else {

                ratings = ratingSystem.searchRatings(keyword);
            }

            // FILTER BY SCORE

            for (String[] row : ratings) {

                if (row.length != 8) {
                    continue;
                }

                if (!selectedScore.equals("All") &&
                        !row[5].equals(selectedScore)) {

                    continue;
                }

                tableModel.addRow(new Object[]{
                    row[0],
                    row[1],
                    row[2],
                    row[3],
                    row[5] + " / 5",
                    row[6],
                    row[7]
                });
            }

            // UPDATE SUMMARY

            averageLabel.setText(
                    String.format(
                            "Average Rating: %.2f / 5",
                            ratingSystem.getAverageRating()
                    )
            );

            totalLabel.setText(
                    "Total Ratings: " +
                    ratingSystem.getTotalRatings()
            );

            if (tableModel.getRowCount() == 0) {

                // No matching search results
                ratingTable.repaint();
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load instructor ratings.\n" +
                    e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // RESET SEARCH

    private void resetSearch() {

        searchField.setText("");
        scoreFilter.setSelectedItem("All");

        loadRatings();
    }

    // RETURN TO INSTRUCTOR DASHBOARD

    private void goBack() {

        Instructor_Menu dashboard =
                new Instructor_Menu(instructorID);

        dashboard.setVisible(true);

        this.dispose();
    }
}
