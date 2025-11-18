// -----------------------------------------------------------------
// Assignment {1}
// Question: {Part II：Implementation}
// Written by: {Haonan_Li and 40187232 && XIAOFENG_ZHANG and 40259607  }
// For COMP 249 Section {QQ} – Winter 2024
// -----------------------------------------------------------------
package Items;

// Class representing a media item, extending the Item class
public class Media extends Item{
    private String type;
    private static long idCounter = 0;

    // Default constructor
    public Media() {
        super();
        this.type = "";
        setID("M" + ++idCounter);
    }

    //Parameterized constructor
    public Media(String name, String author, int yearOfPublication, boolean leased, String leasedBy ,String type) {
        super(name, author, yearOfPublication, leased, leasedBy);
        this.type = type;
        setID("M" + ++idCounter);
    }

    //Static method to create a media item instance
    public static Media createMedia( String name, String author, int yearOfPublication, String type) {

        //Create and return a new Media instance
        return new Media(name, author, yearOfPublication,false,null, type);
    }

    //Copy constructor
    public Media(Media OMedia) {
        super(OMedia);
        this.type = OMedia.type;
    }

    //Getter and Setter.
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getCategory(){
        return "Media";
    }

    //Override getCategory method to return the category of the item
    public String toString(){
        return super.toString() + "type of media: " + type;
    }

    //Override equals method to compare two media items for equality
    public boolean equals(Media OMedia){
        //Check equality of superclass properties and type
        if (!super.equals(OMedia)){
            return false;
        }
        return type.equals(OMedia.type);
    }
}
