// Filename: CHuman.java
// Description: Class to encapsulate the properties of Aerophone instruments activated by human breath (lower class)    
// Author: Santi Macias
// Date Modified: 12/06/2025

public class CHuman extends CAero {

    // CONSTRUCTOR
    public CHuman() {   
        this.setBreath("Human");    // All instruments in this class are human-blowed
        this.setIsBrass(true);      // Set true by default: most human-blown instruments are brass
        // System.out.println("Aerophone (human blowed) instrument created.");
    }

    // MEMBER FUNCTION 
    public void displayInfo() {
        System.out.println("INSTRUMENT INFORMATION:");
        System.out.println("The " + this.getName() + " is an Aerophone instrument (it sounds by the action of air).");
        System.out.print("Within this category, it's classified as ");
        if (this.getBreath() == "Human") {
            System.out.print("Human-blow (air actioned by human action)");
        }
        else { // it should be "Mechanic"
            System.out.print("Mechanic-blow (air actioned by mechanical action)");
        }
        if (this.getIsBrass()) {
            System.out.println(" and it's made of Brass (a common characteristic in this sub-group).");
        }
        else {
            System.out.println(".");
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