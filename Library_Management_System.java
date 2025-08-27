package Mini_Project;

import java.util.*;

class Book {
    int id;
    String title;
    String author;
    double price;

    Book(int id, String title, String author, double price) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.price = price;
    }
}

public class Library_Management_System {
    private static Map<Integer, Book> books = new HashMap<>();
    private static Scanner sc = new Scanner(System.in);

    
    static {
        books.put(1, new Book(1, "Ikigai", "Hector Garcia & Francesc Miralles", 350));
        books.put(2, new Book(2, "Rich Dad Poor Dad", "Robert T. Kiyosaki", 400));
        books.put(3, new Book(3, "The Alchemist", "Paulo Coelho", 300));
        books.put(4, new Book(4, "Atomic Habits", "James Clear", 450));
        books.put(5, new Book(5, "Wings of Fire", "A.P.J. Abdul Kalam", 380));
    }

    public static void addBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        
        if (books.containsKey(id)) {
            System.out.println(" Book ID already exists! Cannot add duplicate.");
            return;
        }

        System.out.print("Enter Book Title: ");
        String title = sc.nextLine();
        System.out.print("Enter Author Name: ");
        String author = sc.nextLine();
        System.out.print("Enter Book Price: ");
        double price = sc.nextDouble();

        books.put(id, new Book(id, title, author, price));
        System.out.println("✅ Book Added Successfully!\n");
    }


    public static void viewBooks() {
        if (books.isEmpty()) {
            System.out.println(" No books available.\n");
        } else {
            System.out.printf("%-5s %-30s %-30s %-10s%n", "ID", "Title", "Author", "Price");
            System.out.println("-------------------------------------------------------------------------------");
            for (Book b : books.values()) {
                System.out.printf("%-5d %-30s %-30s %-10.2f%n", b.id, b.title, b.author, b.price);
            }
        }
    }

    public static void deleteBook() {
        System.out.print("Enter Book ID to Delete: ");
        int id = sc.nextInt();
        if (books.remove(id) != null) {
            System.out.println(" Book Deleted!\n");
        } else {
            System.out.println(" Book Not Found!\n");
        }
    }

    public static void updateBook() {
        System.out.print("Enter Book ID to Update: ");
        int id = sc.nextInt();
        sc.nextLine();
        if (books.containsKey(id)) {
            System.out.print("Enter New Title: ");
            String title = sc.nextLine();
            System.out.print("Enter New Author: ");
            String author = sc.nextLine();
            System.out.print("Enter New Price: ");
            double price = sc.nextDouble();
            books.put(id, new Book(id, title, author, price));
            System.out.println(" Book Updated!\n");
        } else {
            System.out.println(" Book Not Found!\n");
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== Library Menu =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Update Book");
            System.out.println("4. Delete Book");
            System.out.println("5. Exit");
            System.out.print("Choose Option: ");
            int choice = sc.nextInt();
           
            switch (choice) {
            case 1:
                addBook();
                break;
            case 2:
                viewBooks();
                break;
            case 3:
                updateBook();
                break;
            case 4:
                deleteBook();
                break;
            case 5:
                System.out.println(" Exiting Library System...");
                return;
            default:
                System.out.println(" Invalid Choice!\n");
        }


           
              
        }
    }
}
