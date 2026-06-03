// Filename: CSize.java
// Description: Side Class to encapsulate the properties of a Size. Used for variable 'size' in CInstrument.java
// Author: Santi Macias
// Date Modified: 12/06/2025

public class CSize {
    
    // MEMBER VARIABLES
    private double sizHeight;   // [in cm]
    private double sizLength;   // [in cm]
    private double sizWidth;    // [in cm]
    private double sizWeight;   // [in kg]
    private double sizVolume;   // [in cm^3], calculated automatically

    // CONSTRUCTORS
    // Default constructor
    public CSize() {
        this(0.0, 0.0, 0.0, 0.0);
        // System.out.println("Size created.");
    }

    public CSize(double height, double length, double width, double weight) {
        this.h(height);
        this.l(length);
        this.w(width);
        this.kg(weight);
        // System.out.println("Size created.");
    }

    // ACCESSOR FUNCTIONS
    // IMPORTANT NOTE: Some functions below are defined in-line (NO Java Style) for better Readibility!
    
    //      SET
    public void set(double height, double length, double width, double weight) {
        h(height);
        l(length);
        w(width);
        kg(weight);
    }

    public void setH(double val)    { h(val); }
    public void setL(double val)    { l(val); }
    public void setW(double val)    { w(val); }
    public void setKG(double val)   { kg(val); }

    public void h(double val) {
        if (val >= 0.0) {
            sizHeight = val;
            calcV();
        }
    }

    public void l(double val) {
        if (val >= 0.0) {
            sizLength = val;
            calcV();
        }
    }

    public void w(double val) {
        if (val >= 0.0) {
            sizWidth = val;
            calcV();
        }
    }

    public void kg(double val) {
        if (val >= 0.0) {
            sizWeight = val;
        }
    }

    //      GET
    public double getH()    { return sizHeight; }
    public double getL()    { return sizLength; }
    public double getW()    { return sizWidth; }
    public double getKG()   { return sizWeight; }
    public double getV()    { return sizVolume; }

    public double h()   { return sizHeight; }
    public double l()   { return sizLength; }
    public double w()   { return sizWidth; }
    public double kg()  { return sizWeight; }
    public double v()   { return sizVolume; }


    // Function to calculate volume
    private void calcV() {
        sizVolume = sizHeight * sizLength * sizWidth;
    }
}