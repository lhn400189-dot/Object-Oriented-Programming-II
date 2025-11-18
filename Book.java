// -----------------------------------------------------------------
// Assignment {1}
// Question: {Part II：Implementation}
// Written by: {Haonan_Li and 40187232 && XIAOFENG_ZHANG and 40259607  }
// For COMP 249 Section {QQ} – Winter 2024
// -----------------------------------------------------------------
package Items;

//Class representing a book, extending the Item class
public class Book extends Item {

    //Number of pages in the book
    private int numberOfPages;
    private static long idCounter = 0;
   

    //Default constructor
    public Book() {
        super();
        this.numberOfPages = 0;
        setID("B" + ++idCounter);


    }

    //Parameterized constructor
    public Book(String name, String author, int yearOfPublication, boolean leased, String leasedBy ,int numberOfPages) {
        super(name, author, yearOfPublication, leased, leasedBy);
        this.numberOfPages = numberOfPages;
        setID("B" + ++idCounter);
    }

    //Static method to create a book instance for the "B"
    public static Book createBook(String name, String author, int yearOfPublication ,int numberOfPages){

        // Create and return a new Book instance
        return new Book(name, author, yearOfPublication, false, null, numberOfPages);
    }

    // Copy constructor
    public Book(Book OBook) {
        super(OBook);
        this.numberOfPages = OBook.numberOfPages;
    }

    //Getter and Setter
    public int getNumberOfPages() {
        return numberOfPages;
    }

    public void setNumberOfPages(int numberOfPages) {
        this.numberOfPages = numberOfPages;
    }

    public String getCategory(){
        return "Book";
    }

    //Override toString method to provide a string representation of the book
    @Override
    public String toString() {
       return super.toString() + "number of pages: " + numberOfPages;
    }

    //Override equals method to compare two books for equality
    public boolean equals(Book OBook) {
        if (!super.equals(OBook)){
            return false;
        }
        return numberOfPages == OBook.numberOfPages;
    }

}



