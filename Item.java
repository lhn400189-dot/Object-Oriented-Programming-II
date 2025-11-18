// -----------------------------------------------------------------
// Assignment {1}
// Question: {Part II：Implementation}
// Written by: {Haonan_Li and 40187232 && XIAOFENG_ZHANG and 40259607  }
// For COMP 249 Section {QQ} – Winter 2024
// -----------------------------------------------------------------
package Items;

import client.Client;

// Abstract class representing an item
public abstract class Item {

     // Unique identifier for the item
     private String ID;

     //Name of the item
     private String name;

     //Author of the item
     private String author;

     //Year of publication of the item
     private int yearOfPublication;

     // Flag indicating whether the item is currently leased
     private boolean leased;

     //Name of the client who leased the item
     private String leasedBy;

     // Default constructor
     public Item() {
          this.author = "";
          this.name = "";
          this.yearOfPublication = 0;

     }

     // Parameterized constructor
     public Item(String name, String author, int yearOfPublication, boolean leased, String leasedBy) {
          this.name = name;
          this.author = author;
          this.yearOfPublication = yearOfPublication;
          this.leased = leased;
          this.leasedBy = leasedBy;
     }

     // Copy constructor
     public Item(Item OItem) {
          this.name = OItem.name;
          this.author = OItem.author;
          this.yearOfPublication = OItem.yearOfPublication;
     }

     // Getter and Setter
     public String getID() {
          return ID;
     }

     public void setID(String ID) {
          this.ID = ID;
     }

     public String getName() {
          return name;
     }

     public void setName(String name) {
          this.name = name;
     }

     public String getAuthor() {
          return author;
     }

     public void setAuthor(String author) {
          this.author = author;
     }

     public int getYearOfPublication() {
          return yearOfPublication;
     }

     public void setYearOfPublication(int yearOfPublication) {
          this.yearOfPublication = yearOfPublication;
     }

     public boolean getLeased() {
          return leased;
     }

     public void setLeased(boolean leased) {
          this.leased = leased;
     }

     public String getLeasedBy() {
          return leasedBy;
     }

     public void setLeasedBy(String leasedBy) {
          this.leasedBy = leasedBy;
     }

     public String getCategory(){
          return "General";
     }

     //Override toString method to provide a string representation of the item
     @Override
     public String toString() {
          String leaseStatus = leased ? "Leased" : "Available";
          return "Item ID: " + ID +" \n" +
                  "Item name: " + name + "\n" + "author: " + author + "\n" + "year of publication: " + yearOfPublication + "\n" + "Lease Status: " + leaseStatus + "\n" + "Lease by: " + leasedBy + "\n";
     }

     //Override equals method to compare two items for equalityC
     public boolean equals(Item OItem) {
          if (OItem == null) {
               return false;
          }

         return ID != null && ID.equals(OItem.ID) &&
                name != null &&  name.equals(OItem.name) &&
                author != null && author.equals(OItem.author) &&
                 yearOfPublication == OItem.yearOfPublication &&
                 leased == OItem.leased &&
                 leasedBy == OItem.leasedBy;
     }

}
