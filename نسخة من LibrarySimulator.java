/*
    GROUP MEMBERS:

    NAME: ZIYAD KHALED ALSAIF      ID: 446102881
    NAME: YAMMAN MOHAMMED HABKARI  ID: 446103778
    NAME: FERAS WALEED ALDAIJ      ID: 446103583
*/

import java.util.Scanner;

// -----------------------------
// Member class represents a library user
// -----------------------------
class Member {
// Private attributes for each member
    private int id;
    private String name;
    private int borrowedCount;
// Session-specific counters (reset after exiting user menu)
    private int numViewBorrowed;
    private int numBorrows;
    private int numReturns;
    private double sessionFees;

    // Global statistics (shared by ALL members)
    public static double TotalRevenue = 0;
    public static int TotalViewBorrowed = 0;
    public static int TotalBorrows = 0;
    public static int TotalReturns = 0;
// Constructor initializes member info
    public Member(int id, String name, int borrowedCount) {
        this.id = id;
        this.name = name;
        this.borrowedCount = borrowedCount;
    }
// Check if user can borrow less than 5 books
    private boolean canBorrow() {
        return borrowedCount < 5;
    }
// Check if user has books to return
    private boolean canReturn() {
        return borrowedCount > 0;
    }
// Displays current borrowed books count
    public void viewBorrowedCount() {
        System.out.println("You currently have " + borrowedCount + " book(s).");
        numViewBorrowed++;
        TotalViewBorrowed++;
    }
// Allows member to borrow a book if possible
    public boolean borrowOne() {
        if (!canBorrow()) {
            System.out.println("Error: You cannot borrow more than 5 books!");
            return false;
        }
// Update member data
        borrowedCount++;
        numBorrows++;
        sessionFees += 0.50;
// Update global statistics
        TotalBorrows++;
        TotalRevenue += 0.50;

        System.out.println("Book borrowed successfully! (Fee: 0.50)");
        return true;
    }
// Allows member to return a book if possible
    public boolean returnOne() {
        if (!canReturn()) {
            System.out.println("Error: You have no books to return!");
            return false;
        }
// Update member and global counters
        borrowedCount--;
        numReturns++;
        TotalReturns++;

        System.out.println("Book returned successfully!");
        return true;
    }
// Display summary for current user session
    public void displayStatistics() {
        System.out.println("\n--- Session Summary ---");
        System.out.println("Times viewed borrowed count: " + numViewBorrowed);
        System.out.println("Books borrowed this session: " + numBorrows);
        System.out.println("Books returned this session: " + numReturns);
        System.out.println("Session fees: " + sessionFees);
    }
// Reset session counters when user exits to main menu
    public void reset() {
        numViewBorrowed = 0;
        numBorrows = 0;
        numReturns = 0;
        sessionFees = 0;
    }

    public String getName() {
        return name;
    }
}



// -----------------------------
// Main class that runs the entire program
// -----------------------------
public class LibrarySimulator {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Member m1 = new Member(446102881, "ZIYAD", 0);
        Member m2 = new Member(446103778, "YAMMAN", 0);
        Member m3 = new Member(446103583, "FERAS", 0);

        boolean running = true;  // Controls main loop

        while (running) {
            // Main menu
            System.out.println("\n===== Welcome to the Library System =====");
            System.out.println("1. User: " + m1.getName());
            System.out.println("2. User: " + m2.getName());
            System.out.println("3. User: " + m3.getName());
            System.out.println("4. Login as Administrator");
            System.out.println("5. Exit");
            System.out.print("Select an option: ");

            int choice = input.nextInt();
              // Exit option
            if (choice == 5) {
                System.out.println("Exiting... Goodbye!");
                running = false;
            }
             // User options (1 to 3)
            else if (choice >= 1 && choice <= 3) {

                Member current;
                // Determine the selected user
                if (choice == 1) current = m1;
                else if (choice == 2) current = m2;
                else current = m3;

                boolean active = true;  // Controls user menu

                while (active) {
                    // User menu
                    System.out.println("\n===== User Menu (" + current.getName() + ") =====");
                    System.out.println("1. View Borrowed Books Count");
                    System.out.println("2. Borrow Book");
                    System.out.println("3. Return Book");
                    System.out.println("4. View Session Summary");
                    System.out.println("5. Exit to Main Menu");
                    System.out.print("Select an option: ");

                    int c = input.nextInt();

                    switch (c) {

                        case 1:  // View current borrowed count
                            current.viewBorrowedCount();
                            break;

                        case 2:  // Borrow a book
                            current.borrowOne();
                            break;

                        case 3:  // Return a book
                            current.returnOne();
                            break;

                        case 4:  // Show the session summary
                            current.displayStatistics();
                            break;

                        case 5:  // Exit user menu and reset session stats
                            current.reset();
                            active = false;
                            break;

                        default:
                            System.out.println("Invalid choice!");
                    }
                }
            }
             // Admin menu
            else if (choice == 4) {

                boolean admin = true;

                while (admin) {
                    System.out.println("\n===== Admin Menu =====");
                    System.out.println("1. View Total Revenue");
                    System.out.println("2. Most Frequent Operation");
                    System.out.println("3. Exit");
                    System.out.print("Select an option: ");

                    int adminChoice = input.nextInt();

                    switch (adminChoice) {

                        case 1:
                            System.out.println("Total Revenue: " + Member.TotalRevenue);
                            break;

                        case 2:  // Compare borrow with return operations
                            if (Member.TotalBorrows > Member.TotalReturns)
                                System.out.println("Most Frequent: Borrow");
                            else if (Member.TotalReturns > Member.TotalBorrows)
                                System.out.println("Most Frequent: Return");
                            else
                                System.out.println("Both operations are equal.");
                            break;

                        case 3:  // Exit admin menu
                            admin = false;
                            break;

                        default:
                            System.out.println("Invalid option!");
                    }
                }
            }

            else {
                System.out.println("Invalid option!");
            }
        }

        input.close();
    }
}
