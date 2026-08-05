import java.util.ArrayList;
import java.util.Scanner;
public class LibraryBookManagementSystemUsingArrayList {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> bookTitles = new ArrayList<>();
        ArrayList<String> authors = new ArrayList<>();
        ArrayList<Boolean> availability = new ArrayList<>();

        // Add at least 10 books
        bookTitles.add("Java Basics");
        authors.add("James");
        availability.add(true);

        bookTitles.add("Python Guide");
        authors.add("Eric");
        availability.add(true);

        bookTitles.add("Data Structures");
        authors.add("Mark Allen Weiss");
        availability.add(false);

        bookTitles.add("Algorithms");
        authors.add("Robert");
        availability.add(true);

        bookTitles.add("Database Systems");
        authors.add("Ramez");
        availability.add(true);

        bookTitles.add("Operating Systems");
        authors.add("Abraham Silberschatz");
        availability.add(true);

        bookTitles.add("Computer Networks");
        authors.add("Andrew Tanenbaum");
        availability.add(false);

        bookTitles.add("Artificial Intelligence");
        authors.add("Stuart Russell");
        availability.add(true);

        bookTitles.add("Web Development");
        authors.add("Jon Duckett");
        availability.add(true);

        bookTitles.add("Software Engineering");
        authors.add("Ian Sommerville");
        availability.add(false);


        // Display Library Books
        IO.println("*****   all books with their details   *****");
        System.out.println("Library Books:");
        for (int i = 0; i < bookTitles.size(); i++) {
            System.out.println("Book " + i + ":");
            System.out.println("Title: " + bookTitles.get(i));
            System.out.println("Author: " + authors.get(i));
            if (availability.get(i)) {
                System.out.println("Available: Yes");
            } else {
                System.out.println("Available: No");
            }
            System.out.println();
        }

        // Add new book
        IO.println("*****   Add New Book   *****");
        System.out.print("Enter Book Title: ");
        String newTitle = input.nextLine();

        System.out.print("Enter Author: ");
        String newAuthor = input.nextLine();

        System.out.print("Available (true/false): ");
        boolean newAvailability = input.nextBoolean();

        // Add book information
        bookTitles.add(newTitle);
        authors.add(newAuthor);
        availability.add(newAvailability);
        System.out.println("Book added successfully.");

        // Display updated library data
        System.out.println("Updated Library:");
        for (int i = 0; i < bookTitles.size(); i++) {
            System.out.println("Book " + i + ":");
            System.out.println("Title: " + bookTitles.get(i));
            System.out.println("Author: " + authors.get(i));
            if (availability.get(i)) {
                System.out.println("Available: Yes");
            } else {
                System.out.println("Available: No");
            }
            System.out.println();
        }


        // Update book information
        IO.println("*****   Update Book Information   *****");
        System.out.print("Enter Book Index: ");
        int index = input.nextInt();
        input.nextLine();

        System.out.print("New Title: ");
        String NewTitle = input.nextLine();

        System.out.print("New Author: ");
        String NewAuthor = input.nextLine();

        System.out.print("Available (true/false): ");
        boolean NewAvailability = input.nextBoolean();

        // Update book information
        bookTitles.set(index, NewTitle);
        authors.set(index, NewAuthor);
        availability.set(index, NewAvailability);

        System.out.println("Book updated successfully.");

        // Display updated book information
        System.out.println("Book " + index + ":");
        System.out.println("Title: " + bookTitles.get(index));
        System.out.println("Author: " + authors.get(index));
        if (availability.get(index)) {
            System.out.println("Available: Yes");
        } else {
            System.out.println("Available: No");
        }

        // Search book
        IO.println("*****   Search Book System   *****");
        input.nextLine();
        System.out.print("Enter Book Title: ");
        String searchTitle = input.nextLine();
        if (bookTitles.contains(searchTitle)) {
            int position = bookTitles.indexOf(searchTitle);
            System.out.println("Book found.");
            System.out.println("Book Index: " + position);
            System.out.println("Author: " + authors.get(position));
            if (availability.get(position)) {
                System.out.println("Available: Yes");
            } else {
                System.out.println("Available: No");
            }
        } else {
            System.out.println("Book not found.");
        }
    }
}

