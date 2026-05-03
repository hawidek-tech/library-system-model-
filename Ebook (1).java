package librarysystem.model;

public class Ebook extends Book {
    private double Size;

    public Ebook(String libraryName, String title, double Size) {
        super(libraryName, title);
        this.Size = Size;
    }

    public void displayInfo() {
        super.displayInfo();
        System.out.println("Size: " + Size + " MB");
    }
}