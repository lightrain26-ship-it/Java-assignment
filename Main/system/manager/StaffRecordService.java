package system.manager;

import system.util.*;
import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class StaffRecordService {

    public String[] getHeader(File file){
        List<String[]> row = CRUD.readFile(file);
        if(row.isEmpty()){
            throw new IllegalStateException("File has no header: " + file.getName());
        } else{
            return row.get(0);
        }
    }

        public List<String[]> getRows(File file){
        // 1. read the file
        List<String[]> rows = CRUD.readFile(file);       

        List<String[]> staffRows = new ArrayList<>();        // 2. empty list to collect

        for (int r = 1; r < rows.size(); r++) {               // 3. skip header (row 0)
            String[] row = rows.get(r);
            staffRows.add(row);            //    row -> object, add it
        }
        return staffRows;

    }

    public List<String[]> searchRows(File file, String column1, String value1,
                                     String column2, String value2) {
        String[] header = getHeader(file);

        // find the position of column1
        int index1 = -1;
        for (int i = 0; i < header.length; i++) {
            if (header[i].equalsIgnoreCase(column1)) {
                index1 = i;
                break;
            }
        }
        if (index1 == -1) {
            throw new IllegalArgumentException("No column named: " + column1);
        }

        // find the position of column2 (same as above)
        int index2 = -1;
        for (int i = 0; i < header.length; i++) {
            if (header[i].equalsIgnoreCase(column2)) {
                index2 = i;
                break;
            }
        }
        if (index2 == -1) {
            throw new IllegalArgumentException("No column named: " + column2);
        }

        // keep rows where BOTH columns match (null = any)
        List<String[]> result = new ArrayList<>();
        for (String[] row : getRows(file)) {
            if (index1 >= row.length || index2 >= row.length) {
                continue;   // broken row: skip it
            }
            boolean match1 = value1 == null || row[index1].equalsIgnoreCase(value1);
            boolean match2 = value2 == null || row[index2].equalsIgnoreCase(value2);
            if (match1 && match2) {
                result.add(row);
            }
        }
        return result;
    }

    public List<String[]> searchByDateRange(File file, String dateColumn, LocalDate from, LocalDate to){
        if (from.isAfter(to)) {
            throw new IllegalArgumentException("Start date must not be after the end date.");
        }

        // find the date column's position
        String[] header = getHeader(file);
        int index = -1;
        for (int i = 0; i < header.length; i++) {
            if (header[i].equalsIgnoreCase(dateColumn)) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            throw new IllegalArgumentException("No column named: " + dateColumn);
        }

        // keep the rows whose date falls inside the range
        List<String[]> result = new ArrayList<>();
        for (String[] row : getRows(file)) {
            if (index >= row.length) {
                continue;                              // broken row: skip
            }
            try {
                LocalDate date = LocalDate.parse(row[index].substring(0, 10));   // yyyy-MM-dd part
                if (!date.isBefore(from) && !date.isAfter(to)) {
                    result.add(row);
                }
            } catch (RuntimeException e) {
                // bad or missing date in this row: skip it
            }
        }
        return result;
    }
}

