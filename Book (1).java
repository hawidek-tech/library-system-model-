package librarysystem.model;

public class Book extends Library {
    private String title;

    public Book(String libraryName, String title) {
        super(libraryName);
        this.title = title;
    }

    public void displayInfo() {
        super.displayInfo();
        System.out.println("Book: " + title);
    }

    public static void type() {
        System.out.println("Books are physical resources");
    }
}