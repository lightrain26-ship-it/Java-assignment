import common_code.WriteFile;
import java.io.File;

public class TestRaw {
    public static void main(String[] args) {
        File f = new File("data/instructor.txt");
        
        // Kita paksa tulis 1 baris data dummy ke instructor.txt
        String[] dataBaru = {"INS999", "pass123", "Instructor", "Raw Test", "raw@mail.com", "0123456", "2000-01-01", "Male", "Karate", "BEGINNER", "2024-01-01"};
        
        try {
            WriteFile.appendFile(f, dataBaru);
            System.out.println("Perintah WriteFile.appendFile selesai dijalankan.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}