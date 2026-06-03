// Filename: CElectro.java
// Description: Class to encapsulate the properties of Electrophone instruments (abstract class)
// Author: Santi Macias
// Date Modified: 12/06/2025

public abstract class CElectro extends CInstrument {

    // MEMBER VARIABLES
    protected boolean isPure;       // Variable used to distinguish between 'Pure' and 'Semi' Electrophone instruments

    // CONSTRUCTOR
    public CElectro() {  
        this.isElectric = true;     // All instruments in this class are electric
        this.isPure = false;        // Set as false by default, , defined in lower classes (CPure: true / CSemi: false)
        // System.out.println("Electrophone instrument created.");
    }

    // ACCESSOR FUNCTIONS
    // IMPORTANT NOTE: Some functions below are defined in-line (NO Java Style) for better Readibility!

    //      SET
    public void setIsPure(boolean val) { this.isPure = val; }

    //      GET
    public boolean getIsPure() { return this.isPure; }    
}