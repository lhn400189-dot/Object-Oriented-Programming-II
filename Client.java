// -----------------------------------------------------------------
// Assignment {1}
// Question: {Part II：Implementation}
// Written by: {Haonan_Li and 40187232 && XIAOFENG_ZHANG and 40259607  }
// For COMP 249 Section {QQ} – Winter 2024
// -----------------------------------------------------------------
package client;

// Class representing a client
public class Client  {
    private String id;
    private String name;
    private String phoneNumber;
    private String email;
    private static long idCounter = 0;

    //Default constructor
    public Client(){
        this.id = "C" + ++idCounter;
        this.email = "";
        this.name = "";
        this.phoneNumber = "";
    }

    //Parameterized constructor
    public Client(String name, String phoneNumber, String email) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.id = "C" + ++idCounter;
    }

    //Copy constructor
    public Client(Client OClient){
        this.phoneNumber = OClient.phoneNumber;
        this.name = OClient.name;
        this.email = OClient.email;
    }

    //Getter and Setter
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    //Override toString method to provide a string representation of the client
    @Override
    public String toString() {
        return "Client ID: " + id + "\n" + "Client Name: " + name + "\n" + "Phone Number: " + phoneNumber + "\n" + "Email Address: " + email + "\n";
    }

    //Override equals method to compare two clients for equality
    public boolean equals(Client OClient){
        //Check if OClient is null
        if (OClient == null) {
            return false;
        }
        //Check equality of id, name, email, and phoneNumber
        return id != null && id.equals(OClient.getId()) &&
                name != null && name.equals(OClient.getName()) &&
                email != null && email.equals(OClient.getEmail()) &&
                phoneNumber == OClient.phoneNumber;

    }
}
