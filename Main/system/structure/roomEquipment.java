package system.structure;

import system.facilities_office.issue;
import system.util.CRUD;
import system.util.FileMenu;
import system.util.WriteFile;
import java.util.List;
import java.io.File;
import java.util.ArrayList;

public class roomEquipment {
    private final String roomId;
    private final String roomName;
    private final String equipmentId;
    private int qty;
    
    private static final File ROOMINFO_FILE = new File("data", FileMenu.ROOM);
    private static final File ROOM_FILE = new File("data", FileMenu.ROOMEQUIPMENT);
    private static final File EQUIPMENT_FILE = new File("data", FileMenu.EQUIPMENT);
    private static final String ROLE = "Facilities Officers";
    public static final int MAX_QTY = 1000;

    private static ArrayList<roomEquipment> rmRows = new ArrayList<>();

    // Constructor
    public roomEquipment(String roomId, String roomName, String equipmentId, int qty) {
        if (roomId == null || roomId.trim().isEmpty()) {
            throw new IllegalArgumentException("Room ID cannot be blank.");
        }

        if (roomName == null || roomName.trim().isEmpty()) {
            throw new IllegalArgumentException("Room name cannot be blank.");
        }

        String rName = roomName.trim();

        for (int n = 0; n < rName.length(); n++) {
            char chr = rName.charAt(n);
            if (!Character.isLetter(chr) && chr != ' ') {
                throw new IllegalArgumentException("Room name can only have letters and spaces.");
            }
        }

        if (equipmentId == null || equipmentId.trim().isEmpty()) {
            throw new IllegalArgumentException("Equipment ID cannot be blank.");
        }

        this.roomId = roomId.trim();
        this.roomName = roomName.trim();
        this.equipmentId = equipmentId.trim();
        setQty(qty);
    }

    // Getters
    public String getRoomId() {
        return roomId;
    }

    public String getRoomName() {
        return roomName;
    }

    public String getEquipmentId() {
        return equipmentId;
    }

    public int getQty() {
        return qty;
    }

    // Setters 
    public void setQty(int qty) {
        if (qty < 0) {
            throw new IllegalArgumentException("Equipments quantity in the room cannot be negative.");
        }

        if (qty > MAX_QTY) {
            throw new IllegalArgumentException("Equipments quantity in the room cannot be more than " + MAX_QTY + ".");
        }
        this.qty = qty;
    }

    public String[] toFileLine() {
        return new String[]{
        roomId,
        roomName,
        equipmentId,
        String.valueOf(qty)
        };
    }

    //-------------------------------------------------------------------------------------------------------------------
    public static void loadRoomEquipment() {
        rmRows.clear(); //starts empty, so that loading twice will never duplicate the rows

        List<String[]> rows = CRUD.readFile(ROOM_FILE);

        for (int i =1; i < rows.size(); i++) {
            String[] parts = rows.get(i);

            int qty = Integer.parseInt(parts[3]);
            rmRows.add(new roomEquipment(parts[0], parts[1], parts[2], qty));
        }
    }

    // Get Room Name using Room ID
    public static String getRoomNameById(String roomId) {
        List<String[]> rows = CRUD.readFile(ROOMINFO_FILE);

        for (int i = 1; i < rows.size(); i++) {
            String[] row = rows.get(i);

            if (row[0].equalsIgnoreCase(roomId.trim())) {
                return row[1]; // room name
            }
        }
        return null;
    }

    // Get all room IDs using room name (FOR INSTRUCTOR)
    public static List<String> getRoomIdsByName(String roomName) {
        List<String[]> rows = CRUD.readFile(ROOMINFO_FILE);
        List<String> roomIds = new ArrayList<>();

        for (int i = 1; i < rows.size(); i++) {
            String[] row = rows.get(i);

            if (row[1].trim().equalsIgnoreCase(roomName.trim())) {
                roomIds.add(row[0].trim());
            }
        }
        return roomIds;
    }

    // Other classes can read the list
    public static ArrayList<roomEquipment> getRoomRow() {
        return rmRows;
    }

    public static List<String> RoomOptions() {
        List<String[]> row = CRUD.readFile(ROOMINFO_FILE);
        List<String> Options = new ArrayList<>();

        for (int k = 1; k < row.size(); k++) {
            String[] parts = row.get(k);
            
            if (parts.length >= 2) {
                Options.add(parts[0].trim() + " - " + parts[1].trim()); // room name - room ID
            }
        }
        return Options;
    }

    // The total quantity of each equipment is summed across all rooms
    public static int getTotalQty(String equipmentId) {
        int total = 0;

        for (roomEquipment r : rmRows) {
            if (r.getEquipmentId().equals(equipmentId)) {
                total += r.getQty(); 
            }
        }
        return total;
    }

    // Return only the room that belongs to that one equipment
    public static List<roomEquipment> getRoomsForEquipment(String equipmentId) {
        List <roomEquipment> result = new ArrayList<>();

        for (roomEquipment r : rmRows) {
            if (r.getEquipmentId().equals(equipmentId)) {
                result.add(r);
            }
        }
        return result;
    }

    // Recalculates the equipment's total from the room rows and saves it to equipment.txt
    public static void syncTotalQty(String equipmentId) {
        int newTotal = getTotalQty(equipmentId);

        List<String[]> rows = CRUD.readFile(EQUIPMENT_FILE);

        for (int i = 1; i < rows.size(); i++) {
            String[] row = rows.get(i);

            if (row[0].equals(equipmentId)) {
                row[2] = String.valueOf(newTotal);    // column 2 = total_qty
                CRUD.updateRecord(ROLE, EQUIPMENT_FILE, row);
                return; // it's done and it will stop looping
            }
        }
        throw new IllegalArgumentException("Equipment not found: " + equipmentId);
    }

    // Normal room quantity update
    public static void updateRoomQty(String roomId, String equipmentId, int newQty) {
        updateRoomQtySkipIssue(roomId, equipmentId, newQty, null); // no issue to exclude
    }

    // Update the room quantity while skipping the issue currently being disposed
    public static void updateRoomQtySkipIssue(String roomId, String equipmentId, int newQty, String skipIssueId) {
        //Check if the new quantity is valid
        if (newQty < 0) {
            throw new IllegalArgumentException("Room quantity cannot be negative.");
        }

        if (newQty > MAX_QTY) {
            throw new IllegalArgumentException("Room quantity cannot be more than " + MAX_QTY + ".");
        }

        // Calculate the total affected quantity from other issues that are still "In Progress"
        // Skip the current issue because its affected quantity will already be reduced
        int inProgress = 0;

        for (issue is : issue.loadIssue()) {
            if (is.getRoomId().equals(roomId) && is.getEquipmentId().equals(equipmentId) && "In Progress".equals(is.getStatus())
                && (skipIssueId == null || !is.getIssueId().equals(skipIssueId))) {
                inProgress += is.getAffected();
            }
        }

        // To make sure the remaining room quantity is enough for the other "In Progress" issues
        if (newQty < inProgress) {
            throw new IllegalArgumentException("Room quantity cannot be less than " + inProgress + ", because that many are in 'In Progress' issues. Resolve or dispose the issue first.");
        }

        List<String[]> rows = CRUD.readFile(ROOM_FILE);

        for (int i = 1; i < rows.size(); i++) {
            String[] row = rows.get(i);

        // Both columns must match: room_id is column 0, equipment_id is column 2
            if (row[0].equals(roomId) && row[2].equals(equipmentId)) {
                row[3] = String.valueOf(newQty);    // Save new quantity for this room     
                WriteFile.overWriteFile(ROOM_FILE, rows); 

                loadRoomEquipment();         // refresh the in-memory list
                syncTotalQty(equipmentId);   // recalculate total_qty in equipment.txt
                return;
            }
        }
        throw new IllegalArgumentException("This equipment is not in that room");
    }

    // Move this equipment from one room to another room (the quantity stays the same)
    public static void updateRoom(String oldRoomId, String equipmentId, String newRoomId) {
        if (oldRoomId == null || oldRoomId.trim().isEmpty()) {
            throw new IllegalArgumentException("Old room ID cannot be blank.");
        }
        if (equipmentId == null || equipmentId.trim().isEmpty()) {
            throw new IllegalArgumentException("Equipment ID cannot be blank.");
        }
        if (newRoomId == null || newRoomId.trim().isEmpty()) {
            throw new IllegalArgumentException("New room ID cannot be blank.");
        }

        oldRoomId = oldRoomId.trim();
        equipmentId = equipmentId.trim();
        newRoomId = newRoomId.trim();

        String newRoomName = getRoomNameById(newRoomId.trim()); // get the room name using the roomId

        if (newRoomName == null) {
            throw new IllegalArgumentException("Invalid room!");
        }

        if (newRoomId.equals(oldRoomId)) {
            throw new IllegalArgumentException("Please choose a different room!");
        }

        // If the room has an issue still "In Progress", then stop it
        for (issue is : issue.loadIssue()) {
            if (is.getRoomId().equals(oldRoomId) && is.getEquipmentId().equals(equipmentId) && "In Progress".equals(is.getStatus())) {
                throw new IllegalArgumentException("This equipment has an issue 'In Progress' in that room. Resolve it first.");
            }
        }

        List<String[]> rows = CRUD.readFile(ROOM_FILE);
        String[] neww = null;   // the row we want to move

        for (int i = 1; i < rows.size(); i++) {
            String[] row = rows.get(i);

            // the new room must not have this equipment already
            if (row[0].equals(newRoomId) && row[2].equals(equipmentId)) {
                throw new IllegalArgumentException("That room already has this equipment.");
            }
    
            if (row[0].equals(oldRoomId) && row[2].equals(equipmentId)) {
                neww = row;
            }
        }

        if (neww == null) {
            throw new IllegalArgumentException("This equipment is not in that room");
        }

        neww[0] = newRoomId;     // change the room ID
        neww[1] = newRoomName.trim();   // change the room name
        WriteFile.overWriteFile(ROOM_FILE, rows);
        loadRoomEquipment();
    }
}