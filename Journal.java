// -----------------------------------------------------------------
// Assignment {1}
// Question: {Part II：Implementation}
// Written by: {Haonan_Li and 40187232 && XIAOFENG_ZHANG and 40259607  }
// For COMP 249 Section {QQ} – Winter 2024
// -----------------------------------------------------------------
package Items;

// Class representing a journal, extending the Item class
public class Journal extends Item {
    private int volumeNumber;
    private static long idCounter = 0;

    // Default constructor
    public Journal(){
        super();
        this.volumeNumber = 0;
        setID("J" + ++idCounter);
    }

    // Parameterized constructor
    public Journal(String name, String author, int yearOfPublication, boolean leased, String leasedBy ,int volumeNumber) {
        super(name, author, yearOfPublication, leased, leasedBy);
        this.volumeNumber = volumeNumber;
        setID("J" + ++idCounter);
    }

    // Static method to create a journal instance
    public static Journal createJournal( String name, String author, int yearOfPublication, int volumeNumber) {
        // Create and return a new Journal instance
        return new Journal(name, author, yearOfPublication,false,null,volumeNumber);
    }

    //Copy constructor
    public Journal(Journal OJournal) {
        super(OJournal);
        this.volumeNumber = OJournal.volumeNumber;
    }

    //Getter and Setter.
    public int getVolumeNumber() {
        return volumeNumber;
    }

    public void setVolumeNumber(int volumeNumber) {
        this.volumeNumber = volumeNumber;
    }

    public String getCategory(){
        return "Journal";
    }

    //Override getCategory method to return the category of the item
    public String toString(){
        return super.toString() + "volume Number: " + volumeNumber;
    }

    // Override equals method to compare two journals for equality
    public boolean equals(Journal OJournal){
        //Check equality of superclass properties and volumeNumber
        if (!super.equals(OJournal)){
            return false;
        }
        return volumeNumber == OJournal.volumeNumber;
    }
}
