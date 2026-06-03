// Filename: CInstrument.java
// Description: Class to encapsulate the properties of an Instrument (base-abstract class)
// Author: Santi Macias
// Date Modified: 12/06/2025

public abstract class CInstrument {
    
    // MEMBER VARIABLES
    protected String name;
    protected String brand;
    protected String model;
    protected String serialNum;
    protected String material;
    protected CSize size;               // CSize includes Height, Length, Width, Weight (see CSize.java)
    protected CColor color;             // RGB Color as R, G, B (see CColor.java)
    protected int yom;                  // Year of Manufacture
    protected String yomInfo;
    protected boolean selfSupport;      // Whether the instrument is self-supporting (like a piano) or not.
    protected boolean isElectric;       // Whether the instrument is electric or acoustic.
    protected int numKeys;              
    protected String vibMode;           // Vibration mode. Specific (except rare cases) for Idio and Membrano.
    protected int numStrings;           
    protected int numValves;         
    protected int numHoles;          
    protected int numUnits;             // Number of units that compose the instrument (e.g., Maracas have 2 units)

    // CONSTRUCTORS
    public CInstrument() {   
        color = new CColor();           // Default color is black (0,0,0), defined in CColor.java
        size = new CSize();             // Default is 0.0 for all dimensions, defined in CSize.java

        // DEFAULT VALUES 
        //      Most string values are set as "Unknown", and floats & int as 0 (or 0.0). This can be useful for debugging purposes.
        //      Boolean set according most common cases.
        this.setName("Unknown");
        this.setBrand("Unknown");
        this.setModel("Unknown");
        this.setSerialNum("Unknown");
        this.setMaterial("Unknown");
        this.setSize(0.0, 0.0, 0.0, 0.0);
        this.setColor(0, 0, 0);
        this.setYOM(0);
        this.setYOMInfo("Unknown");
        this.setSelfSupport(false); // Most instruments are not self-supporting (exception e.g., Big pianos)
        this.setIsElectric(false);  // Most instruments are acoustic (this is set to true in constructor for CElectro class)
        this.setNumKeys(0);         // Most instruments do not have keys like pianos or accordions.
        this.setVibMode("NA");      // Set as NA (Not Applicable) for most instruments. This is updated in constructor for CIdio and CMembrano classes.
        this.setNumStrings(0);      // Only some instruments have strings (e.g., Guitars).
        this.setNumValves(0);       // Only some instruments have valves (e.g., Trumpets).
        this.setNumHoles(0);        // Only some instruments have holes (e.g., Flutes).
        this.setNumUnits(1);        // Most instruments are defined by 1 unit (exception e.g., Maracas)
        // System.out.println("Instrument created.");
    }

    // ACCESSOR FUNCTIONS
    // IMPORTANT NOTE: Some functions below are defined in-line (NO Java Style) for better Readibility!

    //      SET
    public void setInstrument(String val_name, String val_brand, String val_model, String serialNum, String material) {
        this.setName(val_name);
        this.setBrand(val_brand);
        this.setModel(val_model);
        this.setSerialNum(serialNum);
        this.setMaterial(material);
    }

    public void setName(String val)         { this.name = val; }
    public void setBrand(String val)        { this.brand = val; }
    public void setModel(String val)        { this.model = val; }
    public void setSerialNum(String val)    { this.serialNum = val; }
    public void setMaterial(String val)     { this.material = val; }

    public void setSize(double height, double length, double width, double weight) { 
        this.size.set(height, length, width, weight);
    }   

    public void setColor(int r, int g, int b) { 
        this.color.set(r, g, b); 
    }
    
    public void setYOM(int val)             { this.yom = val; }   
    public void setYOMInfo(String val)      { this.yomInfo = val; }   
    public void setSelfSupport(boolean val) { this.selfSupport = val; }
    public void setIsElectric(boolean val)  { this.isElectric = val; }
    public void setNumKeys(int val)         { this.numKeys = val; }
    public void setVibMode(String val)      { this.vibMode = val; }
    public void setNumStrings(int val)      { this.numStrings = val; }
    public void setNumValves(int val)       { this.numValves = val; }
    public void setNumHoles(int val)        { this.numHoles = val; }
    public void setNumUnits(int val)        {this.numUnits = val; }

    //      GET
    public String getName()         { return this.name; }
    public String getBrand()        { return this.brand; }
    public String getModel()        { return this.model; }
    public String getSerialNum()    { return this.serialNum; }
    public String getMaterial()     { return this.material; }
    public CSize getSize()          {  return this.size; }
    public CColor getColor()        { return this.color; }
    public int getYOM()             { return this.yom; }
    public String getYOMInfo()      { return this.yomInfo; }
    public boolean getSelfSupport() { return this.selfSupport; }
    public boolean getIsElectric()  { return this.isElectric; }
    public int getNumKeys()         { return this.numKeys; }
    public String getVibMode()      { return this.vibMode; }
    public int getNumStrings()      { return this.numStrings; }
    public int getNumValves()       { return this.numValves; }
    public int getNumHoles()        { return this.numHoles; }
    public int getNumUnits()        { return this.numUnits; }

    // MEMBER FUNCTION (Abstract, defined in lower derived classes)
    public abstract void displayInfo();
}