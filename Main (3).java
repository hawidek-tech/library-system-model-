package librarysystem.main;

import librarysystem.model.*;

public class Main {
    public static void main(String[] args) {

        Book b = new Book("Abrhot Library", "Java Basics");
        b.displayInfo();

        System.out.println();

        Ebook e = new Ebook("Abrhot Library", "OOP Guide", 5);
        e.displayInfo();

        System.out.println();

        User u = new User("Abrhot Library", "Hawi");
        u.displayInfo();

        System.out.println();

        Library.type();
        Book.type();

        System.out.println();

        Rules r = new Rules();
        r.showRules();

        // Multiple inheritance {} Not allowed in Java
    }
}