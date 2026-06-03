// Filename: CStruck.java
// Description: Class to encapsulate the properties of Chordophone instruments activated by struck string (lower class)
// Author: Santi Macias
// Date Modified: 12/06/2025

public class CStruck extends CChordo {

    // CONSTRUCTOR
    public CStruck() {   
        this.setHasSoundbox(true);  // Set true by default: most instruments in this class have soundboxes
        this.setHasBow(false);      // Set false by default: instruments in this class do not use bows (some exceptions)
        // System.out.println("Chordophone instrument (Struck string activated) created.");
    }

    // MEMBER FUNCTION 
    public void displayInfo() {
        System.out.println("INSTRUMENT INFORMATION:");
        System.out.println("The " + this.getName() + " is a Chordophone instrument (the sound is produced by the vibration of strings).");
        System.out.print("It's sub-classified as Chordo-'Struck' since the strings are hit with a mallet or similar object.");
        if (this.getHasSoundbox() ) {
            System.out.print(" The " + this.getName() + " has a soundbox to amplify the sound.");
        }
        if (this.getHasBow()) {
            System.out.println("    The " + this.getName() + " - although not sub-classified as Chordo-'Bow' - uses a bow to produce the sound.");
        }
        System.out.println();

        System.out.println("MODEL INFORMATION:");
        System.out.println("The model " + this.getModel() + " was manufactured by " + this.getBrand() + " in " + this.getYOM() + " (" + this.getYOMInfo() + ").");
        System.out.println("For the serial number " + this.getSerialNum() + ", the characteristics are:");
        System.out.println("- Material:           " + this.getMaterial());
        System.out.println("- Color code (RGB):   (" + this.getColor().r() + ", " + this.getColor().g() + ", " + this.getColor().b() + ")");
        System.out.println("- Size:");
        System.out.println("    Height:         " + this.getSize().getH() + " cm");
        System.out.println("    Length:         " + this.getSize().getL() + " cm");
        System.out.println("    Width:          " + this.getSize().getW() + " cm");
        System.out.println("- Weight:           " + this.getSize().w() + " kg");
        System.out.println("- Other characteristics:");
        if (this.getNumKeys() > 0) {
            System.out.println("    Number of Keys:     " + this.getNumKeys());
        }
        if (this.getNumStrings() > 0) {
            System.out.println("    Number of Strings:  " + this.getNumStrings());
        }
        if (this.getNumValves() > 0) {
            System.out.println("    Number of Valves:   " + this.getNumValves());
        }
        if (this.getNumHoles() > 0) {
            System.out.println("    Number of Holes:    " + this.getNumHoles());
        }   
        if (this.getSelfSupport()){
            System.out.println("    The " + this.getModel() + " " + this.getName() + " (SN " + this.getSerialNum() + ") is self-supporting. ");
        }
        if (this.getNumUnits() > 1) {
            System.out.println("    The " + this.getModel() + " " + this.getName() + " (SN " + this.getSerialNum() + ") is composed by " + this.getNumUnits() + " elements.");
        }
        System.out.println();
    } 
}