// -----------------------------------------------------------------
// Assignment {1}
// Question: {Part II：Implementation}
// Written by: {Haonan_Li and 40187232 && XIAOFENG_ZHANG and 40259607  }
// For COMP 249 Section {QQ} – Winter 2024
// -----------------------------------------------------------------
package librarymanagementapp;
import Items.Book;
import Items.Item;
import Items.Journal;
import Items.Media;
import client.Client;

import java.util.Scanner;

public class Main {

    //Method to print the main menu
    public static void printMainMenu() {
        System.out.println(" Welcome to FunReadings Library Management System! ");
        System.out.println(" 1. Add an item");
        System.out.println(" 2. Delete an item");
        System.out.println(" 3. Change information of an item");
        System.out.println(" 4. List all items in a specific category");
        System.out.println(" 5. Print all items");
        System.out.println(" 6. Add a client");
        System.out.println(" 7. Edit a client");
        System.out.println(" 8. Delete a client");
        System.out.println(" 9. Lease an item to a client");
        System.out.println(" 10. Return an item from a client");
        System.out.println(" 11. Show all items leased by a client");
        System.out.println(" 12. Show all leased items");
        System.out.println(" 13. Exit");
        System.out.print("Please select an option:");
    }

        //Method to copy media items
    public static Media[] copyBooks(Media[] originalArray) {
        // Create a new array with the same length as the original array
        Media[] copiedArray = new Media[originalArray.length];
        // Iterate through the original array
        for (int i = 0; i < originalArray.length; i++) {
            // Create a new Book object as a copy of each element in the original array
            copiedArray[i] = new Media(originalArray[i]);
            copiedArray[i].setID(originalArray[i].getID());
        }
        return copiedArray;
    }

    //Method to run a predefined scenario
    public static void runPredefinedScenario() {

        // Create a library instance
        Library library = new Library();

        //Create clients
        Client client1 = new Client("Haonan LI", "5146610423", "lhn10@outlook.com");
        Client client2 = new Client("Peter", "13501052350", "lhn100@hotmail.com");
        Client client3 = new Client("Lisa", "13693594625", "xu.lihua1993@hotmail.com");


        //Create books
        Book book1 = new Book("Java Programming", "John", 2020, true, "C001", 500);
        Book book2 = new Book("C++ Programming", "Mack", 1997, false, null, 400);
        Book book3 = new Book("Python Programming", "Peter", 1755, false, null, 300);

        //Create journals
        Journal journal1 = new Journal("Science Journal", "Lisa", 2005, false, null, 19);
        Journal journal2 = new Journal("Computer Journal", "Jack", 1877, false, null, 15);
        Journal journal3 = new Journal("Doctor Journal", "Wang", 1998, true, "C002", 13);

        //Create medias
        Media media1 = new Media("Green book", "Honey", 2023, false, null, "Movie");
        Media media2 = new Media("Music center", "LI", 2025, true, "C003", "Music CD");
        Media media3 = new Media("Podcast", "July", 2014, false, null, "DVD");

        //Print information of predefined items
        System.out.println(book1.toString());
        System.out.println();
        System.out.println(book2.toString());
        System.out.println();
        System.out.println(book3.toString());
        System.out.println();
        System.out.println(journal1.toString());
        System.out.println();
        System.out.println(journal2.toString());
        System.out.println();
        System.out.println(journal3.toString());
        System.out.println();
        System.out.println(media1.toString());
        System.out.println();
        System.out.println(media2.toString());
        System.out.println();
        System.out.println(media3.toString());
        System.out.println();
        System.out.println(client1.toString());
        System.out.println();
        System.out.println(client2.toString());
        System.out.println();
        System.out.println(client3.toString());


        //Compare equality of items
        System.out.println("Are book1 and book2 equal? " + book1.equals(book2));
        System.out.println("Are book1 and journal1 equal? " + book1.equals(journal1));
        System.out.println("Are book1 and a book with similar values equal? " + book1.equals(new Book("Java Programming", "John", 2020, true, "C001", 500)));
        System.out.println();

        //Build arrays of predefined items
        Book[] booksArray = {book1, book2, book3};
        Journal[] journalsArray = {journal1, journal2, journal3};
        Media[] mediaArray = {media1, media2, media3};
        Item[] allItemsArray = {book1, book2, book3, journal1, journal2, journal3, media1, media2, media3};

        //Find the biggest book
        Book biggestBook = library.getBiggestBook(booksArray);
        if (biggestBook != null) {
            System.out.println("The biggest book is:");
            System.out.println("ID: " + biggestBook.getID());
            System.out.println("Name: " + biggestBook.getName());
            System.out.println("Author: " + biggestBook.getAuthor());
            System.out.println("Year of Publication: " + biggestBook.getYearOfPublication());
            System.out.println("Number of Pages: " + biggestBook.getNumberOfPages());
            System.out.println();
        } else {
            System.out.println("No books found.");
        }

        //Copy media array
        Media[] copiedMediaArray = copyBooks(mediaArray);
        System.out.println("Copied Media Array:");
        for (Media media : copiedMediaArray) {
            System.out.println(media.toString());
            System.out.println();

        }
    }


    public static void main(String[] args) {

        Library library = new Library();

        Scanner mykey = new Scanner(System.in);
        System.out.print("Do you want to run a predefined scenario (Y/N)?");
        String choices = mykey.nextLine();
        if (choices.equalsIgnoreCase("Y")) {
            runPredefinedScenario();
        }else {
            boolean answer = true;
            while (answer) {
                printMainMenu();
                int myChoice = mykey.nextInt();
                System.out.println();
                switch (myChoice) {
                    // Adding an item
                    case 1: {
                        System.out.println("Enter item type (1 for Book, 2 for Journal, 3 for Media):");
                        int itemType = mykey.nextInt();
                        mykey.nextLine();

                        //choose witch one to add.
                        switch (itemType) {
                            case 1: {
                                System.out.println("Enter book name:");
                                String name = mykey.nextLine();
                                System.out.println("Enter book author:");
                                String author = mykey.nextLine();
                                System.out.println("Enter book year of publication:");
                                int yearOfPublication = mykey.nextInt();
                                mykey.nextLine();
                                System.out.println("Enter book number of pages:");
                                int numberOfPages = mykey.nextInt();
                                mykey.nextLine();

                                //Using createBook method to add the new Book
                                Book newBook = Book.createBook(name, author, yearOfPublication, numberOfPages);
                                library.addItem(newBook);
                                System.out.println();
                                break;
                            }

                            //To add journal
                            case 2: {
                                System.out.println("Enter journal name:");
                                String name = mykey.nextLine();
                                System.out.println("Enter journal author:");
                                String author = mykey.nextLine();
                                System.out.println("Enter journal year of publication:");
                                int yearOfPublication = mykey.nextInt();
                                mykey.nextLine();
                                System.out.println("Enter journal volume Number:");
                                int volumeNumber = mykey.nextInt();
                                mykey.nextLine();

                                Journal newJournal = Journal.createJournal(name, author, yearOfPublication, volumeNumber);

                                //Calling the addItem method
                                library.addItem(newJournal);
                                System.out.println();
                                break;
                            }

                            //add the Media.
                            case 3: {
                                System.out.println("Enter Media name:");
                                String name = mykey.nextLine();
                                System.out.println("Enter Media author:");
                                String author = mykey.nextLine();
                                System.out.println("Enter Media year of publication:");
                                int yearOfPublication = mykey.nextInt();
                                mykey.nextLine();
                                System.out.println("Enter Media type:");
                                String type = mykey.nextLine();
                                mykey.nextLine();

                                Media newMedia = Media.createMedia(name, author, yearOfPublication,type);

                                library.addItem(newMedia);
                                System.out.println();
                                break;
                            }
                        }
                        break;
                    }
                    // Deleting an item
                    case 2: {
                        System.out.println("Enter item ID to delete:");
                        String itemIdToDelete = mykey.next();
                        boolean itemFound = false;
                        for (int i = 0; i < library.getItemCount(); i++) {
                            if (library.getItems()[i].getID().equals(itemIdToDelete)) {
                                library.deleteItem(library.getItems()[i]);
                                itemFound = true;
                                System.out.println();
                                break;
                            }
                        }
                        // In case the item not found.
                        if (!itemFound) {
                            System.out.println("Item not found.");
                        }
                        System.out.println();
                        break;
                    }

                    // Changing information of an item
                    case 3: {
                        mykey.nextLine();
                        System.out.println("Enter item ID: ");
                        String itemId = mykey.nextLine();
                        System.out.println("Enter new item name: ");
                        String newName = mykey.nextLine();
                        System.out.println("Enter new item author: ");
                        String newAuthor = mykey.nextLine();
                        System.out.println("Enter new item year of publication: ");
                        int newYearOfPublication = mykey.nextInt();
                        mykey.nextLine();

                        // Changing information of a book
                        char firstLetter = itemId.toUpperCase().charAt(0);
                        if (firstLetter == 'B') {
                            System.out.println("Enter new number of pages: ");
                            int newNumberOfPages = mykey.nextInt();
                            mykey.nextLine();
                            library.changeInformation(itemId, newName, newAuthor, newYearOfPublication, newNumberOfPages, null, 0);

                            // Changing information of a media
                        } else if (firstLetter == 'M') {
                            System.out.println("Enter new type: ");
                            String newType = mykey.nextLine();
                            library.changeInformation(itemId, newName, newAuthor, newYearOfPublication, 0, newType, 0);

                            //// Changing information of a journal
                        } else if (firstLetter == 'J') {
                            System.out.println("Enter new volume number:");
                            int newVolumeNumber = mykey.nextInt();
                            library.changeInformation(itemId, newName, newAuthor, newYearOfPublication, 0, null, newVolumeNumber);

                        } else {
                            //In case invalid item ID.
                            System.out.println("Invalid item ID.");
                        }
                        System.out.println();
                        break;

                    }

                    //Listing all items in a specific category
                    case 4: {
                        System.out.println("Select category:");
                        System.out.println("1. Book");
                        System.out.println("2. Media");
                        System.out.println("3. Journal");
                        int choice = mykey.nextInt();
                        mykey.nextLine();
                        switch (choice) {
                            // list all Book item
                            case 1: {
                                library.listItemsInCategory("Book");
                                System.out.println();
                                break;
                            }
                            //list all media item
                            case 2: {
                                library.listItemsInCategory("Media");
                                System.out.println();
                                break;
                            }
                            //list all journal.
                            case 3: {
                                library.listItemsInCategory("Journal");
                                System.out.println();
                                break;
                            }
                        }
                        break;
                    }
                    // Printing all items
                    case 5: {
                        library.printAllItems();
                        break;
                    }
                    // Adding a client
                    case 6: {
                        mykey.nextLine();
                        System.out.println("Enter client name: ");
                        String Name = mykey.nextLine();
                        System.out.println("Enter client phone number: ");
                        String PhoneNumber = mykey.nextLine();
                        System.out.println("Enter client Email address: ");
                        String EmailAddress = mykey.nextLine();
                        Client newClient = new Client(Name, PhoneNumber, EmailAddress);

                        //Calling the addClient method
                        library.addClient(newClient);
                        System.out.println();
                        break;
                    }
                    case 7: {
                        // Editing a client
                        mykey.nextLine();
                        System.out.println("Enter client ID: ");
                        String clientId = mykey.nextLine();
                        System.out.println("Enter new client name: ");
                        String newName = mykey.nextLine();
                        System.out.println("Enter new client phone number: ");
                        String newPhoneNumber = mykey.nextLine();
                        System.out.println("Enter new client Email address: ");
                        String newEmailAddress = mykey.nextLine();
                        library.editClient(clientId, newName, newPhoneNumber, newEmailAddress);
                        break;
                    }
                    case 8: {
                        // Deleting a client
                        mykey.nextLine();
                        System.out.println("Enter client ID to delete:");
                        String clientIdToDelete = mykey.nextLine();
                        boolean clientFound = false;
                        for (int i = 0; i < library.getClientCount(); i++) {
                            if (library.getClients()[i].getId().equals(clientIdToDelete)) {
                                library.deleteClient(library.getClients()[i]);
                                clientFound = true;
                                break;
                            }
                        }
                        if (!clientFound) {
                            System.out.println("Client not found.");
                        }
                        System.out.println();
                        break;
                    }

                    // Leasing an item to a client
                    case 9: {
                        System.out.println("Enter client ID:");
                        String clientId = mykey.next();
                        System.out.println("Enter item ID to lease:");
                        String itemId = mykey.next();
                        library.leaseItemToClient(clientId, itemId);
                        break;
                    }
                    // Returning an item from a client
                    case 10: {
                        System.out.println("Enter item ID to return:");
                        String itemId = mykey.next();
                        library.returnItemFromClient(itemId);
                        break;
                    }
                    // Showing all items leased by a client
                    case 11: {
                        System.out.println("Enter client ID:");
                        String clientId = mykey.next();
                        library.showItemsLeasedByClient(clientId);
                        break;
                    }
                    // Showing all leased items
                    case 12: {
                        library.showAllLeasedItems();
                        break;
                    }
                    // Exiting program
                    case 13:{
                        answer = false;
                        System.out.println("Exiting program.");
                        mykey.close(); // Close scanner to release resources
                        return;
                    }

                }
            }


        }


    }
}