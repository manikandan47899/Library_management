package Mini_Project;

import java.util.*;

class Book {
    private int id;
    private String title;
    private String author;
    private double price;

    public Book(int id, String title, String author, double price) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public double getPrice() { return price; }

    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setPrice(double price) { this.price = price; }
}

class Library {
    private Map<Integer, Book> books = new HashMap<>();
    private Scanner sc = new Scanner(System.in);

    public Library() {
      
        books.put(1, new Book(1, "Ikigai", "Hector Garcia & Francesc Miralles", 350));
        books.put(2, new Book(2, "Rich Dad Poor Dad", "Robert T. Kiyosaki", 400));
        books.put(3, new Book(3, "The Alchemist", "Paulo Coelho", 300));
        books.put(4, new Book(4, "Atomic Habits", "James Clear", 450));
        books.put(5, new Book(5, "Wings of Fire", "A.P.J. Abdul Kalam", 380));
    }

    public void addBook() {
        try {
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
            System.out.println(" Book Added Successfully!\n");
        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter correct data types.");
            sc.nextLine(); 
        }
    }

    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println(" No books available.\n");
        } else {
            System.out.printf("%-5s %-30s %-30s %-10s%n", "ID", "Title", "Author", "Price");
            System.out.println("-------------------------------------------------------------------------------");
            for (Book b : books.values()) {
                System.out.printf("%-5d %-30s %-30s %-10.2f%n",
                        b.getId(), b.getTitle(), b.getAuthor(), b.getPrice());
            }
        }
    }

    public void deleteBook() {
        try {
            System.out.print("Enter Book ID to Delete: ");
            int id = sc.nextInt();
            if (books.remove(id) != null) {
                System.out.println(" Book Deleted!\n");
            } else {
                System.out.println(" Book Not Found!\n");
            }
        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Enter a number.");
            sc.nextLine();
        }
    }

    public void updateBook() {
        try {
            System.out.print("Enter Book ID to Update: ");
            int id = sc.nextInt();
            sc.nextLine();

            if (books.containsKey(id)) {
                Book book = books.get(id);
                System.out.print("Enter New Title: ");
                book.setTitle(sc.nextLine());
                System.out.print("Enter New Author: ");
                book.setAuthor(sc.nextLine());
                System.out.print("Enter New Price: ");
                book.setPrice(sc.nextDouble());
                System.out.println(" Book Updated!\n");
            } else {
                System.out.println(" Book Not Found!\n");
            }
        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter correct data types.");
            sc.nextLine();
        }
    }
}

public class Library_Management_System {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Library Menu =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Update Book");
            System.out.println("4. Delete Book");
            System.out.println("5. Exit");
            System.out.print("Choose Option: ");

            try {
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        library.addBook();
                        break;
                    case 2:
                        library.viewBooks();
                        break;
                    case 3:
                        library.updateBook();
                        break;
                    case 4:
                        library.deleteBook();
                        break;
                    case 5:
                        System.out.println(" Exiting Library System...");
                        sc.close();
                        System.exit(0);
                        break;
                    default:
                        System.out.println(" Invalid Choice!\n");
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Enter a number between 1-5.");
                sc.nextLine(); 
            }
        }
    }
}
