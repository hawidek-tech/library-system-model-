package librarysystem.model;

public class User extends Library {
    private String userName;

    public User(String libraryName, String userName) {
        super(libraryName);
        this.userName = userName;
    }

    public void displayInfo() {
        System.out.println(userName + " uses " + super.libraryName);
    }
}