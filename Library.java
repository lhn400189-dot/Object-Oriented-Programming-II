// -----------------------------------------------------------------
// Assignment {1}
// Question: {Part II：Implementation}
// Written by: {Haonan_Li and 40187232 && XIAOFENG_ZHANG and 40259607  }
// For COMP 249 Section {QQ} – Winter 2024
// -----------------------------------------------------------------
package librarymanagementapp;
import Items.Item;
import Items.Book;
import Items.Media;
import Items.Journal;
import client.Client;
public class Library  {
    // Stores all items in the library
    private Item[] items;
    // Stores all clients in the library
    private Client[] clients;
    // Number of clients
    private int clientCount;
    // Number of items
    private int itemCount;
    //A two-dimensional array storing the corresponding Item ID and Client ID.
    private String[][] leasedItems;

    // Arrays to store different types of items
    private Book[] books;
    private Journal[] journals;
    private Media[] media;

    // Default constructor
    public Library(){

        this.items = new Item[1000];
        this.clients = new Client[1000];
        this.clientCount = 0;
        this.itemCount = 0;
        this.leasedItems = new String[1000][1000];
        this.books = new Book[1000];
        this.journals = new Journal[1000];
        this.media = new Media[1000];
    }

    // Parameterized constructor
    public Library(Item[] items, Client[] clients, int clientCount, int itemCount, String[][] leasedItems, Book[] books, Journal[] journals, Media[] media) {
        this.items = items;
        this.clients = clients;
        this.clientCount = clientCount;
        this.itemCount = itemCount;
        this.leasedItems = leasedItems;
        this.books = books;
        this.media = media;
        this.journals = journals;
    }

    // Copy constructor
    public Library(Library OLibrary){
        this.items = OLibrary.items;
        this.clients = OLibrary.clients;
        this.itemCount = OLibrary.itemCount;
        this.clientCount = OLibrary.clientCount;
        this.leasedItems = OLibrary.leasedItems;
    }

    // Getters and setters
    public Item[] getItems() {
        return items;
    }

    public void setItems(Item[] items) {
        this.items = items;
    }

    public Client[] getClients() {
        return clients;
    }

    public void setClients(Client[] clients) {
        this.clients = clients;
    }

    public int getClientCount() {
        return clientCount;
    }

    public void setClientCount(int clientCount) {
        this.clientCount = clientCount;
    }

    public int getItemCount() {
        return itemCount;
    }

    public void setItemCount(int itemCount) {
        this.itemCount = itemCount;
    }

    public String[][] getLeasedItems() {
        return leasedItems;
    }

    public void setLeasedItems(String[][] leasedItems) {
        this.leasedItems = leasedItems;

    }

    //This addItem method is responsible for adding an item to the library.
    public void addItem(Item item){
        //Use instanceof to check if the item is one of the valid types
        if (item instanceof Book || item instanceof Journal || item instanceof Media){
            //If the item is of any valid type, add the item to the items array,
            // indexed by the current itemCount, and then increment itemCount.
            items[itemCount++] = item;

            System.out.println("Item added successfully.");
        }else {
            System.out.println("Invalid item type.");
        }


    }

    //The deleteItem method is used to remove an item from the library's item.
    public void deleteItem(Item item) {
        //Use the items array to find items that match a given ID.
        for (int i = 0; i < itemCount; i++) {
            //Starting from the index of the match, the subsequent elements in the array are shifted one position to the left to fill the gap left by the deleted item.
            if (items[i].equals(item)) {
                for (int j = i; j < itemCount - 1; j++) {
                    items[j] = items[j + 1];
                }
                //The last element of the array is set to null to free up memory.
                items[itemCount - 1] = null;
                //The itemCount counter is decremented.
                itemCount--;
                System.out.println("Item deleted successfully.");
                return;
            }
        }
        System.out.println("Item not found.");
    }



    //changeInformation method is responsible for updating the information of an item in the library based on its unique ID.
    public void changeInformation(String itemID, String newName,
                                  String newAuthor,
                                  int newYearOfPublication,
                                  int newNumberOfPages,
                                  String newType, int newVolumeNumber){
        //Through the items array using a for loop to find the item with the matching ID.
        for (int i = 0; i < itemCount; i++){
            String id = items[i].getID();
            char firstLetter = id.charAt(0);
            //Within the loop, checks if the first letter of the item's ID corresponds to a specific type (e.g., 'B' for Book, 'M' for Media, 'J' for Journal),
            //and if the item is an instance of that type.
            if (firstLetter == 'B' && items[i] instanceof Book && items[i].getID().equals(itemID)){
                //casts the item to its specific type (e.g., Book, Media, Journal)
                Book bookItem = (Book) items[i];
                //updates information accordingly using the provided parameters.
                bookItem.setName(newName);
                bookItem.setAuthor(newAuthor);
                bookItem.setYearOfPublication(newYearOfPublication);
                bookItem.setNumberOfPages(newNumberOfPages);
                System.out.println("Book information changed successfully.");
                return;
            } else if (firstLetter == 'M' && items[i] instanceof Media && items[i].getID().equals(itemID)) {
                Media mediaItem = (Media) items[i];
                mediaItem.setName(newName);
                mediaItem.setAuthor(newAuthor);
                mediaItem.setYearOfPublication(newYearOfPublication);
                mediaItem.setType(newType);
                System.out.println("Media information changed successfully.");
                return;
            }else if (firstLetter == 'J' && items[i] instanceof Journal && items[i].getID().equals(itemID)){
                Journal journalItem = (Journal) items[i];
                journalItem.setName(newName);
                journalItem.setAuthor(newAuthor);
                journalItem.setYearOfPublication(newYearOfPublication);
                journalItem.setVolumeNumber(newVolumeNumber);
                System.out.println("Journal information changed successfully.");
                return;
            }
        }
        System.out.println("Item not found.");
    }

    //To display all items belonging to a specific category in the library.
    public void listItemsInCategory(String category){
        System.out.println("Items in category: " + category);
        System.out.println();
        //Through the items array using a for loop.
        for (int i = 0; i < itemCount; i++){
            if (items[i].getCategory().equalsIgnoreCase(category)){
                //prints the item's details using the toString method.
                System.out.println(items[i].toString());
                //check the lease status.
                System.out.println("Lease status: " + (items[i].getLeased() ? "Leased" : "Available"));
                System.out.println();
            }
        }
    }


    //print all Items in the library using the printAllItems method.
    public void printAllItems(){
        System.out.println("Printing all items: ");
        System.out.println();
        //Through the items array using a for loop.
        for (int i = 0; i < itemCount; i++){
            // check the item is instance of Book.
            if (items[i] instanceof Book){
                //casts the item to its specific type (e.g., Book, Media, Journal)
                Book book = (Book) items[i];
                System.out.println("ID= " + book.getID());
                System.out.println("Name= " + book.getName());
                System.out.println("Author= " + book.getAuthor());
                System.out.println("Year of publication= " + book.getYearOfPublication());
                if (items[i].getLeased()) {
                    System.out.println("Lease status= Leased");
                } else {
                    System.out.println("Lease status= Available");
                }
                System.out.println("Number of pages= " + book.getNumberOfPages());
                System.out.println();
            } else if (items[i] instanceof Journal) {
                Journal journal = (Journal) items[i];
                System.out.println("ID= " + journal.getID());
                System.out.println("Name= " + journal.getName());
                System.out.println("Author= " + journal.getAuthor());
                System.out.println("Year of publication= " + journal.getYearOfPublication());
                if (items[i].getLeased()) {
                    System.out.println("Lease status= Leased");
                } else {
                    System.out.println("Lease status= Available");
                }
                System.out.println("Volume number= " + journal.getVolumeNumber());
                System.out.println();
            } else if (items[i] instanceof Media) {
                Media media = (Media) items[i];
                System.out.println("ID= " + media.getID());
                System.out.println("Name= " + media.getName());
                System.out.println("Author= " + media.getAuthor());
                System.out.println("Year of publication= " + media.getYearOfPublication());
                if (items[i].getLeased()) {
                    System.out.println("Lease status= Leased");
                } else {
                    System.out.println("Lease status= Available");
                }
                System.out.println("Type= " + media.getType());
                System.out.println();
            }
        }
    }

    // To add a new client to the library's client list
    public void addClient(Client client){
        //check if the client list is full or not.
        if (clientCount >= clients.length){
            System.out.println("Cannot add client. Library is full.");
            return;
        }
        //check the client ID is unique or not.
        for (int i = 0; i < clientCount; i++) {
            if (clients[i].getId().equals(client.getId())){
                System.out.println("Cannot add client. ID is not unique.");
                return;
            }
        }
        // adds the new client to the clients array at the index indicated by clientCount
        clients[clientCount] = client;
        //increments clientCount
        clientCount++;

        System.out.println("Client added successfully.");
    }


    // To modify the information of a client in the library
    public void editClient(String id, String name, String phoneNumber, String emailAddress){
        //Through the clients array using a for loop to find the client with the given ID
        for (int i = 0; i < clientCount; i++) {
            //make sure the ID is equal
            if (clients[i].getId().equals(id)){
                clients[i].setName(name);
                clients[i].setPhoneNumber(phoneNumber);
                clients[i].setEmail(emailAddress);
                System.out.println("Client information updated successfully.");
                System.out.println();
                return;
            }
        }
        System.out.println("Client not found.");
    }

    //Removing a client from the library's client list
    public void deleteClient(Client client){
        // Through the clients array using a for loop to find the index of the client that matches the given client object
        for (int i = 0; i < clientCount; i++) {
            // if matching client is found
            if (clients[i].equals(client)) {
                //Starting from the index of the match, the subsequent elements in the array are
                //shifted one position to the left to fill the gap left by the deleted item.
                for (int j = i; j < clientCount - 1; j++) {
                    clients[j] = clients[j + 1];
                }
                //array to null to release the memory occupied by the last client
                clients[clientCount - 1] = null;
                //decrements the clientCount
                clientCount--;
                System.out.println("Client deleted successfully.");
                return;
            }
        }
        System.out.println("Client not found.");
    }

    //leasing an item to a client
    public void leaseItemToClient(String clientId, String itemId){
        // track whether the specified client and item are found
        boolean clientFound = false;
        boolean itemFound = false;

        //Through the clients array using a for loop to find the client ID
        for (int i = 0; i < clientCount; i++) {
            if (clients[i].getId().equals(clientId)){
                //If a matching client is found, clientFound is set to true
                clientFound = true;
                //through the items array using another loop to find the item ID
                for (int j = 0; j < itemCount; j++) {
                    if (items[j].getID().equals(itemId)){
                        //If a matching client is found, itemFound is set to true
                        itemFound = true;
                        //item is found and it is not leased
                        if (!items[j].getLeased()){
                            //Marks the item as leased.
                            items[j].setLeased(true);
                            //updates its leased by information
                            items[j].setLeasedBy(clientId);
                            leasedItems[i][j] = clientId;
                            System.out.println("Item leased successfully.");
                        }else {
                            System.out.println("Item is already leased.");
                        }
                        break;
                    }
                }
                //In case the item not found.
                if (!itemFound){
                    System.out.println("Item not found.");
                }
                break;
            }
        }
        //The client not found.
        if (!clientFound){
            System.out.println("Client not found.");
        }
        System.out.println();
    }

    // returning an item that was leased by a client back to the library
    public void returnItemFromClient(String itemId) {
        //track the item is found or not
        boolean itemFound = false;
        //through the items array using a loop to find the item ID
        for (int i = 0; i < itemCount; i++) {
            // If a matching item is found, it sets its leased status to false
            if (items[i].getID().equals(itemId)) {
                items[i].setLeased(false);
                itemFound = true;

                //Through the leasedItems array to find any records of the item being leased by clients
                for (int j = 0; j < clientCount; j++) {
                    for (int k = 0; k < itemCount; k++)
                {
                        //If such records are found, set to null, indicating that the item is no longer leased by any client.
                        if (leasedItems[j][i] != null) {
                            leasedItems[j][i] = null;
                        }
                    }
                }
                System.out.println("Item returned successfully.");
                break;
            }
        }
        //In case the item is not found
        if (!itemFound) {
            System.out.println("Item not found.");
            System.out.println();
        }
    }

    //To display the items leased by a specific client.
    public void showItemsLeasedByClient(String clientId) {
        System.out.println("Items leased by client " + clientId + " :");

        //through the clients array to find the client ID
        for (int i = 0; i < clientCount; i++) {
            if (clients[i].getId().equals(clientId)) {
                //If the client is found, through the leasedItems array to check items leased by client.
                for (int j = 0; j < itemCount; j++) {
                    if (leasedItems[i][j] != null) {
                        //use toSting method to display information of the items
                        System.out.println(items[j].toString());
                        System.out.println();
                    }
                }
                return;
            }
        }

        System.out.println("Client not found.");
        System.out.println();
    }

    // Displaying all items that are currently leased in the library
    public void showAllLeasedItems() {
        //Track of whether any leased items are found
        boolean anyLeasedItem = false;

        //through the items array to check each item's lease status
        for (int i = 0; i < itemCount; i++) {
            //If an item is found to be leased
            if (items[i].getLeased()) {
                //set the anyLeasedItem is true
                anyLeasedItem = true;
                ////use toSting method to display information of the items
                System.out.println(items[i].toString());
                System.out.println();
            }
        }
        //In case No items are currently leased
        if (!anyLeasedItem) {
            System.out.println("No items are currently leased.");
        }
    }


    // find the book with the most pages from a given array of books
    public Book getBiggestBook(Book[] booksArray) {
        //Checks if the length of the booksArray is 0
        if (booksArray.length == 0) {
            return null;
        }

        // initializes a variable and sets it to the first book in the array.
        Book biggestBook = booksArray[0];
        // From the second element of the array, it iterates through the entire array of books.
        for (int i = 1; i < booksArray.length; i++) {
            if (booksArray[i] != null) {
                // The current book is greater than the number of pages of the current biggestBook,
                // updates the biggestBook variable to be the current book.
                if (booksArray[i].getNumberOfPages() > biggestBook.getNumberOfPages()) {
                    biggestBook = booksArray[i];
                }
            }
        }
        return biggestBook;
    }

}



