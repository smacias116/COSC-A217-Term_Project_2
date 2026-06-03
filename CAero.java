// Filename: CAero.java
// Description: Class to encapsulate the properties of Aerophone instruments (abstract class)
// Author: Santi Macias
// Date Modified: 12/06/2025

public abstract class CAero extends CInstrument {
    
    // MEMBER VARIABLES
    protected String breath;    // Unique value to define in child classes (CHuman: "Human" / CMechanic: "Mechanic")
    protected boolean isBrass;  // Unique property across some Aerophone instruments

    // CONSTRUCTOR
    public CAero() {  
        this.breath = "";       // Set as empty by default, defined in lower classes  
        this.isBrass = false;   // Set as false by default, defined in lower classes
        // System.out.println("Aerophone instrument created.");
    }

    // ACCESSOR FUNCTIONS
    // IMPORTANT NOTE: Some functions below are defined in-line (NO Java Style) for better Readibility!

    //      SET
    public void setBreath(String val)   { this.breath = val; }
    public void setIsBrass(boolean val) { this.isBrass = val; }

    //      GET
    public String getBreath()   { return this.breath; }
    public boolean getIsBrass() { return this.isBrass; }    
}