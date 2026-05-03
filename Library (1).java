package librarysystem.model;

public class Library {
    protected String libraryName;

    public Library(String libraryName) {
        this.libraryName = libraryName;
        System.out.println("Library created");
    }

    public void displayInfo() {
        System.out.println("This is a library");
    }

    public static void type() {
        System.out.println("Libraries store books");
    }
}