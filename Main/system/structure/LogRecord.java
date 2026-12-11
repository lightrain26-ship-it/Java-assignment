package system.structure;

import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import system.util.CRUD;
import system.util.FileMenu;

public class LogRecord {
    private String recordID;
    private String actionType;
    private String accountID;
    private String accountName;
    private String accountRole;
    private String performedBy;
    private LocalDate actionDate;
    private String fieldChanged;
    private String oldValue;
    private String newValue;
    
    // FOR MY CODE WO DE TIAN ERROR WAK.. IF U DELETE IT.. EACH OF MY CLASSS BECOME NULL..
    public LogRecord( String accountID, String accountName){
        this.accountID = accountID;
        this.accountName = accountName;
    }
    
    public LogRecord(String recordID,
                     String actionType,
                     String accountID,
                     String accountName,
                     String accountRole,
                     String performedBy,
                     LocalDate actionDate,
                     String fieldChanged,
                     String oldValue,
                     String newValue){
        this.recordID = recordID;
        this.actionType = actionType;
        this.accountID = accountID;
        this.accountName = accountName;
        this.accountRole = accountRole;
        this.performedBy = performedBy;
        this.actionDate = actionDate;
        this.fieldChanged = fieldChanged;
        this.oldValue = oldValue;
        this.newValue = newValue;
                     }

        public static LogRecord fromRow(String[] row){
        return new LogRecord(
            row[0],                    // recID
            row[1],                    // action TYPE
            row[2],                    // ACCOUNT ID
            row[3],                    // ACCOUNT NAME
            row[4],                    // ACCOUNT ROLE
            row[5],                   // PERFORM BY - ADMIN OR MANAGER
            LocalDate.parse( row[6]),  // ACTION DATE
            row[7],                   // FILECHANGED
            row[8],                   // OLD VALUE
            row[9]                  // NEW VALUE
        ); 
    }

   public String getActionType(){
        return actionType;
    }

    public String getperformedBy(){
        return performedBy;
    }
    public String getrecordID(){
        return recordID;
    }

    public String getAccountID(){
        return accountID;
    }

    public String getAccountName(){
        return accountName;
    }

    public String getAccountRole(){
        return accountRole;
    }

    public LocalDate getActionDate(){
        return actionDate;
    }

    public String getFieldChanged(){
        return fieldChanged;
    }

    public String getOldValue(){
        return oldValue;
    }

    public String getNewValue(){
        return newValue;
    }

    @Override
    public String toString(){
        return recordID + " | " + actionType + " | " + accountID + " | " + accountName + " | "
             + accountRole + " | " + performedBy + " | " + actionDate + " | "
             + fieldChanged + " | " + oldValue + " | " + newValue;
    }
    
    public static List<LogRecord> loadLogRecords(){
        List<String[]> read = CRUD.readFile(new File("data", FileMenu.ADMINRECORD));
        List<LogRecord> res = new ArrayList<>();
        read.remove(0);
        
        for(String[] r : read){
            res.add(fromRow(r));
        }
        
        return res;
    }
    
    public static LogRecord findDeleted(String id){
        for(LogRecord lr : loadLogRecords()){
            if(!lr.getActionType().equalsIgnoreCase("DELETE")){
                continue;
            }
            
            if(id.equals(lr.getAccountID())){
                return new LogRecord(lr.getAccountID(), lr.getAccountName());
            }
        }
        return null; // PLEASE BIE RETURN NULL, WO DE TOU YAO BAOZHA LE..
    }
}

