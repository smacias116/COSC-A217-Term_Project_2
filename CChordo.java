// Filename: CChordo.java
// Description: Class to encapsulate the properties of Chordophoone instruments (abstract class)
// Author: Santi Macias
// Date Modified: 12/06/2025

public abstract class CChordo extends CInstrument {

    // MEMBER VARIABLES
    protected boolean hasSoundbox;  // Unique property across some Chordophone instruments
    protected boolean hasBow;       // Unique property across some Chordophone instruments

    // CONSTRUCTOR
    public CChordo() {  
        this.hasSoundbox = false;   // Set as false by default, defined in lower classes
        this.hasBow = false;        // Set as false by default, defined in lower classes (true for all 'Bow' instruments)
        // System.out.println("Chordophone instrument created.");
    }

    // ACCESSOR FUNCTIONS
    // IMPORTANT NOTE: Some functions below are defined in-line (NO Java Style) for better Readibility!

    //      SET
    public void setHasSoundbox(boolean val) { this.hasSoundbox = val; }
    public void setHasBow(boolean val)      { this.hasBow = val; }

    //      GET
    public boolean getHasSoundbox() { return this.hasSoundbox; }
    public boolean getHasBow()      { return this.hasBow; }       
}