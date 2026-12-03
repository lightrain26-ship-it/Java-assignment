/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package General;

/**
 *
 * @author ASUS
 */
public enum ScheError {
    MISSING ("Missing schedule Id"),
    PAST_SCHE("Cannot modify past schedule or past date"),
    SUCCESS("Succeed!"), 
    CANCELLED_CLASS("Class is cancelled"), 
    FAILED("Failed to create");
    
    //need to set contructor if we initiate or make the description, or else red underline
    private String desc;
    private ScheError(String desc){
        this.desc = desc;
    }
    
    public String getDesc(){
        return desc;
    }
    
}
