// Filename: CColor.java
// Description: Side Class to encapsulate the properties of a Color. Used for variable 'color' in CInstrument.java
// Author: Santi Macias
// Date Modified: 12/06/2025

public class CColor {
    
    final int MIN_VALUE = 0;    
    final int MAX_VALUE = 255;      

    // MEMBER VARIABLES
    private int colorR;
    private int colorG;
    private int colorB;

    // CONSTRUCTORS
    // Default constructor
    public CColor() {
        set(0, 0, 0);
        // System.out.println("Color created.");
    }

    public CColor(int red, int green, int blue) {
        set(red, green, blue);
        // System.out.println("Color created.");
    }


    // ACCESSOR FUNCTIONS
    // IMPORTANT NOTE: Some functions below are defined in-line (NO Java Style) for better Readibility!

    //      SET
    public void set(int red, int blue, int green) {
        this.r(red);
        this.g(green);
        this.b(blue);
    }

    public void r(int val) {
        if (val >= MIN_VALUE && val <= MAX_VALUE) colorR = val;
    }

    public void g(int val) {
        if (val >= MIN_VALUE && val <= MAX_VALUE) colorG = val;
    }

    public void b(int val) {
        if (val >= MIN_VALUE && val <= MAX_VALUE) colorB = val;
    }

    //      GET
    public int r() {return colorR;}
    public int g() {return colorG;}
    public int b() {return colorB;}
}