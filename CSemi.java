// Filename: CSemi.java
// Description: Class to encapsulate the properties of Mecano-Electrophone instruments (lower class)
// Author: Santi Macias
// Date Modified: 12/06/2025

public class CSemi extends CElectro {

    // CONSTRUCTOR
    public CSemi() {   
        this.setIsPure(false);  // Set false: ALL instruments in this group are semi-electric (not pure electric)
        // System.out.println("Semi-Electrophone instrument created.");
    }

    // MEMBER FUNCTION 
    public void displayInfo() {
        System.out.println("INSTRUMENT INFORMATION:");
        System.out.print("The " + this.getName() + " is an Electrophone instrument");
        if (this.getIsPure()) {
            System.out.print(" (it produces sounds by electrical action).");
        }
        else {
            System.out.print(", considered 'semi' (or Mechano-Electrophone) because it uses electricity to amplify sounds (but the sounds are produced mechanically).");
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