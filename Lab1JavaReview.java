import java.util.Scanner;

public class Lab1JavaReview {
    private static final int MAX_BOOKS = 5;
    private static String[] bookTitles = new String[MAX_BOOKS];
    private static String[] bookStatuses = new String[MAX_BOOKS];
    private static int bookCount = 0;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        System.out.println("=== LIBRARY MANAGEMENT SYSTEM ===");

        while (running) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice (1-5): ");

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    updateBookStatus();
                    break;
                case 3:
                    showBooks();
                    break;
                case 4:
                    generateReport();
                    break;
                case 5:
                    System.out.println("Thank you for using the Library Management System. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice! Please enter a number between 1 and 5.");
            }

            if (running) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }

        scanner.close();
    }

    private static void displayMainMenu() {
        System.out.println("\n=== MAIN MENU ===");
        System.out.println("1. Add Book");
        System.out.println("2. Update Book Status");
        System.out.println("3. Show All Books");
        System.out.println("4. Generate Report");
        System.out.println("5. Exit");
        System.out.println("==================");
    }

    private static void addBook() {
        System.out.println("\n=== ADD NEW BOOK ===");

        if (bookCount >= MAX_BOOKS) {
            System.out.println("Cannot add more books! Maximum limit of " + MAX_BOOKS + " books reached.");
            return;
        }

        scanner.nextLine(); // Clear buffer
        System.out.print("Enter book title: ");
        String title = scanner.nextLine().trim();

        if (title.isEmpty()) {
            System.out.println("Book title cannot be empty!");
            return;
        }

        bookTitles[bookCount] = title;
        bookStatuses[bookCount] = "Available";
        bookCount++;

        System.out.println("Book added successfully!");
        System.out.println("Current book count: " + bookCount + "/" + MAX_BOOKS);
    }

    private static void updateBookStatus() {
        System.out.println("\n=== UPDATE BOOK STATUS ===");

        if (bookCount == 0) {
            System.out.println("No books available in the system.");
            return;
        }

        showBooks();
        int bookNumber = getIntInput("Enter the book number to update: ");

        if (bookNumber < 1 || bookNumber > bookCount) {
            System.out.println("Invalid book number! Please enter a number between 1 and " + bookCount + ".");
            return;
        }

        int index = bookNumber - 1;
        String currentStatus = bookStatuses[index];
        String newStatus;

        if (currentStatus.equals("Available")) {
            newStatus = "Borrowed";
        } else {
            newStatus = "Available";
        }

        bookStatuses[index] = newStatus;
        System.out.println("Book status updated successfully!");
        System.out.println("'" + bookTitles[index] + "' is now: " + newStatus);
    }

    private static void showBooks() {
        System.out.println("\n=== ALL BOOKS ===");

        if (bookCount == 0) {
            System.out.println("No books available in the system.");
            return;
        }

        System.out.printf("%-6s %-30s %-12s%n", "No.", "Title", "Status");
        System.out.println("----------------------------------------------");

        for (int i = 0; i < bookCount; i++) {
            System.out.printf("%-6d %-30s %-12s%n",
                    (i + 1),
                    truncateString(bookTitles[i], 28),
                    bookStatuses[i]);
        }
    }

    private static void generateReport() {
        System.out.println("\n=== LIBRARY REPORT ===");

        if (bookCount == 0) {
            System.out.println("No books available in the system.");
            return;
        }

        int availableCount = 0;
        int borrowedCount = 0;

        for (int i = 0; i < bookCount; i++) {
            if (bookStatuses[i].equals("Available")) {
                availableCount++;
            } else {
                borrowedCount++;
            }
        }

        System.out.println("Total books registered: " + bookCount);
        System.out.println("Available books: " + availableCount);
        System.out.println("Borrowed books: " + borrowedCount);

        // Show percentage breakdown
        if (bookCount > 0) {
            double availablePercent = (availableCount * 100.0) / bookCount;
            double borrowedPercent = (borrowedCount * 100.0) / bookCount;

            System.out.printf("Available: %.1f%% | Borrowed: %.1f%%\n",
                    availablePercent, borrowedPercent);
        }
    }

    private static int getIntInput(String prompt) {
        while (true) try {
            System.out.print(prompt);
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter a valid number.");
        }
    }

    private static String truncateString(String str, int maxLength) {
        if (str.length() <= maxLength) {
            return str;
        }
        return str.substring(0, maxLength) + "..";
    }
}
