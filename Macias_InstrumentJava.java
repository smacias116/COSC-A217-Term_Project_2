// Filename: Macias_InstrimentJava.java
// Description: The main entry point for the Instrument objects
// Author: Santi Macias
// Date Modified: 12/06/2025

public class Macias_InstrumentJava {

        public static final int MAX_INSTRUMENTS = 10;  
        private static CInstrument[] instrumentsList = new CInstrument[MAX_INSTRUMENTS];
        private static int lastInstrumentIndex = 0;

        public static void main(String args[]) {

            // CREATING AND SETTING UP VARIOUS INSTRUMENT OBJECTS (ONE FOR EACH LOWER CLASS)

            // (0)  Selmer AS42 (Saxophone)
            instrumentsList[lastInstrumentIndex] = new CHuman();
            ((CHuman)instrumentsList[lastInstrumentIndex]).setInstrument(
                "Alto Saxophone", 
                "Selmer", 
                "AS42", 
                "SX24058721", 
                "Brass body with lacquer finish");
            ((CHuman)instrumentsList[lastInstrumentIndex]).setSize(15.0, 64.0, 18.0, 2.4); 
            ((CHuman)instrumentsList[lastInstrumentIndex]).setColor(218, 165, 32);
            ((CHuman)instrumentsList[lastInstrumentIndex]).setYOM(2023);
            ((CHuman)instrumentsList[lastInstrumentIndex]).setYOMInfo("Current production model");
            ((CHuman)instrumentsList[lastInstrumentIndex]).setNumValves(22);
            ((CHuman)instrumentsList[lastInstrumentIndex]).setNumHoles(21);
            // As a CHuman class, Breath is set to "Human" and IsBrass is set to true by default.
            // Other properties as default as set in CInstrument constructor.
            lastInstrumentIndex++;  // Incrementing index for next instrument.


            // (1)  Honer Bravo III 72 (Accordion)         
            instrumentsList[lastInstrumentIndex] = new CMechanic();
            ((CMechanic)instrumentsList[lastInstrumentIndex]).setInstrument(
                "Accordion",
                "Hohner",
                "Bravo III 72",
                "HN23049712", 
                "Wood, metal, plastic, leather bellows");
            ((CMechanic)instrumentsList[lastInstrumentIndex]).setSize(20.0, 40.0, 18.0, 7.5); 
            ((CMechanic)instrumentsList[lastInstrumentIndex]).setYOM(2023);
            ((CMechanic)instrumentsList[lastInstrumentIndex]).setYOMInfo("Current production model");
            ((CMechanic)instrumentsList[lastInstrumentIndex]).setNumKeys(41);
            // As a CMechanic class, Breath is set to "Mechanic" and IsBrass is set to false by default. 
            // Other properties as default as set in CInstrument constructor.   
            lastInstrumentIndex++;


            // (2)  Stradivarius 1715 'Titian' Replica (Violin)    
            instrumentsList[lastInstrumentIndex] = new CBow();
            ((CBow)instrumentsList[lastInstrumentIndex]).setInstrument(
                "Violin",
                "Stradivarius",
                "1715 'Titian' Replica",
                "STRAD-1715-RPL-9821",
                "Maple, spruce, ebony, horsehair (bow)");
            ((CBow)instrumentsList[lastInstrumentIndex]).setSize(59.0, 36.0, 20.5, 0.45); 
            ((CBow)instrumentsList[lastInstrumentIndex]).setColor(140, 90, 40); 
            ((CBow)instrumentsList[lastInstrumentIndex]).setYOM(2024);
            ((CBow)instrumentsList[lastInstrumentIndex]).setYOMInfo("Modern handcrafted violin inspired by the Stradivarius Titian");
            ((CBow)instrumentsList[lastInstrumentIndex]).setNumStrings(4);  
            ((CBow)instrumentsList[lastInstrumentIndex]).setNumHoles(2);    // F-holes on the soundbox
            // As a CBow class, HasSoundbox and HasBow are set to true by default.
            // Other properties as default as set in CInstrument constructor.         
            lastInstrumentIndex++;


            // (3)  Lyon & Healy Style 23 (Pedal Harp)
            instrumentsList[lastInstrumentIndex] = new CPluck();
            ((CPluck)instrumentsList[lastInstrumentIndex]).setInstrument(
                "Pedal Harp",
                "Lyon & Healy",
                "Style 23",
                "LH23-2024-58192",
                "Maple, spruce, steel, gut/nylon strings");
            ((CPluck)instrumentsList[lastInstrumentIndex]).setSize(180.0, 55.0, 30.0, 36.0);
            ((CPluck)instrumentsList[lastInstrumentIndex]).setColor(215, 180, 130);
            ((CPluck)instrumentsList[lastInstrumentIndex]).setYOM(2024);
            ((CPluck)instrumentsList[lastInstrumentIndex]).setYOMInfo("Professional concert pedal harp, current production model");
            ((CPluck)instrumentsList[lastInstrumentIndex]).setSelfSupport(true);  // Stands upright by itself (by default SelfSupport is set to false in all classes)
            ((CPluck)instrumentsList[lastInstrumentIndex]).setNumStrings(47); 
            // As a CPluck class, HasSoundbox and HasBow are set to false by default.
            // Other properties as default as set in CInstrument constructor. 
            lastInstrumentIndex++;


            // (4)  Steinway & Sons D Concert Grand (Classical Piano)
            instrumentsList[lastInstrumentIndex] = new CStruck();
            ((CStruck)instrumentsList[lastInstrumentIndex]).setInstrument(
                "Classical Piano",
                "Steinway & Sons",
                "Model D Concert Grand",
                "SD-2024-11952", 
                "Spruce soundboard, hard rock maple rim, and laminated hardwood action");
            ((CStruck)instrumentsList[lastInstrumentIndex]).setSize(101.0, 274.0, 157.0, 480.0);
            // Color is Black, with RGB (0, 0, 0), as default set in CInstrument constructor. 
            ((CStruck)instrumentsList[lastInstrumentIndex]).setYOM(2024);
            ((CStruck)instrumentsList[lastInstrumentIndex]).setYOMInfo("Flagship concert grand piano, current professional model");
            ((CStruck)instrumentsList[lastInstrumentIndex]).setSelfSupport(true);   // It thas own legs (by default SelfSupport is set to false in all classes)
            ((CStruck)instrumentsList[lastInstrumentIndex]).setNumKeys(88); 
            ((CStruck)instrumentsList[lastInstrumentIndex]).setNumStrings(243);     // 3 String per note in mid/high register, and 1 or 2 in bass.
            ((CStruck)instrumentsList[lastInstrumentIndex]).setHasSoundbox(false);  // By default is true for CStruck class (Not the case for this piano).
            // As a CStruck class, HasBow is set to false by default.
            // Other properties as default as set in CInstrument constructor. 
            lastInstrumentIndex++;


            // (5)  Fender Telecaster (Electric Guitar)
            instrumentsList[lastInstrumentIndex] = new CSemi();
            ((CSemi)instrumentsList[lastInstrumentIndex]).setInstrument(
                "Electric Guitar",
                "Fender",
                "Telecaster",
                "US22048673",              
                "Wood (various)");
            ((CSemi)instrumentsList[lastInstrumentIndex]).setSize(4.5, 100.0, 33.0, 4.5);
            ((CSemi)instrumentsList[lastInstrumentIndex]).setColor(242, 198, 73);
            ((CSemi)instrumentsList[lastInstrumentIndex]).setYOM(2022);
            ((CSemi)instrumentsList[lastInstrumentIndex]).setYOMInfo("New model, still in production");
            ((CSemi)instrumentsList[lastInstrumentIndex]).setNumStrings(6);
            // In this case, isElectric is set to true as it is CElectro instrument.
            // As an CElectro instrument, it has a distinctice property: isPure. This is set to false for CSemi class.
            // Other properties as default as set in CInstrument constructor.
            lastInstrumentIndex++;


            // (6)  Yamaha P-125 (Digital Piano) 
            instrumentsList[lastInstrumentIndex] = new CPure();
            ((CPure)instrumentsList[lastInstrumentIndex]).setInstrument(
                "Digital Piano",
                "Yamaha",
                "P-125",
                "YS23048912", 
                "Plastic and Metal");
            ((CPure)instrumentsList[lastInstrumentIndex]).setSize(15.0, 132.0, 28.0, 11.0); 
            ((CPure)instrumentsList[lastInstrumentIndex]).setColor(200, 200, 200); 
            ((CPure)instrumentsList[lastInstrumentIndex]).setYOM(2023);
            ((CPure)instrumentsList[lastInstrumentIndex]).setYOMInfo("Current production model");
            ((CPure)instrumentsList[lastInstrumentIndex]).setNumKeys(88);
            // In this case, isElectric is set to true as it is CElectro instrument.
            // As an CElectro instrument, it has a distinctice property: isPure. This is set to true for CPure class.
            // Other properties as default as set in CInstrument constructor.
            lastInstrumentIndex++;


            instrumentsList[lastInstrumentIndex] = new CMembrano();
            // (7)  Latin Percussion Aspire (Bongos)
            ((CMembrano)instrumentsList[lastInstrumentIndex]).setInstrument(
                "Bongos",
                "LP",
                "Aspire Bongos",
                "LP23049877", 
                "Wood shells with natural drumheads");
            ((CMembrano)instrumentsList[lastInstrumentIndex]).setSize(20.0, 33.0, 15.0, 2.5);
            ((CMembrano)instrumentsList[lastInstrumentIndex]).setColor(139, 69, 19);    // Color for Wood brown 
            ((CMembrano)instrumentsList[lastInstrumentIndex]).setYOM(2023);
            ((CMembrano)instrumentsList[lastInstrumentIndex]).setYOMInfo("Current production model");
            ((CMembrano)instrumentsList[lastInstrumentIndex]).setNumUnits(2);               // Composed by two drums
            // Other properties as default as set in CInstrument constructor.   
            lastInstrumentIndex++;


            // (8)  Musser M55 Concert (Xylophone)
            instrumentsList[lastInstrumentIndex] = new CIdio();
            ((CIdio)instrumentsList[lastInstrumentIndex]).setInstrument(
                "Xylophone",
                "Musser",
                "M55 Concert",
                "YX23049888", 
                "Aluminum bars with rosewood frame");
            ((CIdio)instrumentsList[lastInstrumentIndex]).setSize(91.5, 142, 39.5, 62.1); 
            ((CIdio)instrumentsList[lastInstrumentIndex]).setColor(200, 204, 206); 
            ((CIdio)instrumentsList[lastInstrumentIndex]).setYOM(2025);     // Color for grey aluminum
            ((CIdio)instrumentsList[lastInstrumentIndex]).setYOMInfo("Classic model since 1968, still in production");
            ((CIdio)instrumentsList[lastInstrumentIndex]).setNumKeys(55);   // Considering bars as keys
            // Other properties as default as set in CInstrument constructor.       
            lastInstrumentIndex++;

    

            // DISPLAYING INFO FOR EVERY INSTRUMENT IN THE LIST
            System.out.println("\n****INSTRUMENTS INFO DISPLAY****\n");
            for (int i = 0; i < lastInstrumentIndex; i++) {
                System.out.println("_____Instrument #" + (i+1) + "_____");
                instrumentsList[i].displayInfo();
            }
        }
}