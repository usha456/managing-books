public class Book {
    private String title;
    private String author;
    private boolean isBorrowed;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isBorrowed = false;
    }

    public String getTitle() {
        return title;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    public void borrow() {
        isBorrowed = true;
    }

    public void returnBook() {
        isBorrowed = false;
    }

    @Override
    public String toString() {
        return title + " by " + author + (isBorrowed ? " (Borrowed)" : " (Available)");
    }
}
import java.util.ArrayList;

public class User {
    private String name;
    private ArrayList<Book> borrowedBooks;

    public User(String name) {
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void borrowBook(Book book) {
        if (!book.isBorrowed()) {
            book.borrow();
            borrowedBooks.add(book);
            System.out.println(name + " borrowed " + book.getTitle());
        } else {
            System.out.println(book.getTitle() + " is already borrowed.");
        }
    }

    public void returnBook(Book book) {
        if (borrowedBooks.contains(book)) {
            book.returnBook();
            borrowedBooks.remove(book);
            System.out.println(name + " returned " + book.getTitle());
        } else {
            System.out.println(name + " didn't borrow this book.");
        }
    }

    public void showBorrowedBooks() {
        System.out.println(name + " borrowed books:");
        for (Book b : borrowedBooks) {
            System.out.println(" - " + b.getTitle());
        }
    }
}
import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books;
    private ArrayList<User> users;

    public Library() {
        books = new ArrayList<>();
        users = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added: " + book);
    }

    public void addUser(User user) {
        users.add(user);
        System.out.println("User added: " + user.getName());
    }

    public Book findBook(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                return b;
            }
        }
        return null;
    }

    public User findUser(String name) {
        for (User u : users) {
            if (u.getName().equalsIgnoreCase(name)) {
                return u;
            }
        }
        return null;
    }

    public void listBooks() {
        System.out.println("Books in library:");
        for (Book b : books) {
            System.out.println(" - " + b);
        }
    }

    public void listUsers() {
        System.out.println("Library users:");
        for (User u : users) {
            System.out.println(" - " + u.getName());
        }
    }
}
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);
        String command;

        System.out.println("Library System Started.");
        System.out.println("Commands: addBook, addUser, borrow, return, listBooks, listUsers, exit");

        while (true) {
            System.out.print("> ");
            command = scanner.nextLine();

            if (command.equalsIgnoreCase("exit")) break;

            switch (command) {
                case "addBook":
                    System.out.print("Enter title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter author: ");
                    String author = scanner.nextLine();
                    library.addBook(new Book(title, author));
                    break;

                case "addUser":
                    System.out.print("Enter user name: ");
                    String userName = scanner.nextLine();
                    library.addUser(new User(userName));
                    break;

                case "borrow":
                    System.out.print("User name: ");
                    String borrower = scanner.nextLine();
                    System.out.print("Book title: ");
                    String bookToBorrow = scanner.nextLine();
                    User u = library.findUser(borrower);
                    Book b = library.findBook(bookToBorrow);
                    if (u != null && b != null) {
                        u.borrowBook(b);
                    } else {
                        System.out.println("User or Book not found.");
                    }
                    break;

                case "return":
                    System.out.print("User name: ");
                    String returner = scanner.nextLine();
                    System.out.print("Book title: ");
                    String bookToReturn = scanner.nextLine();
                    User u2 = library.findUser(returner);
                    Book b2 = library.findBook(bookToReturn);
                    if (u2 != null && b2 != null) {
                        u2.returnBook(b2);
                    } else {
                        System.out.println("User or Book not found.");
                    }
                    break;

                case "listBooks":
                    library.listBooks();
                    break;

                case "listUsers":
                    library.listUsers();
                    break;

                default:
                    System.out.println("Unknown command.");
            }
        }

        scanner.close();
        System.out.println("Library System Closed.");
    }
}
