/*
    GROUP MEMBERS:

    NAME: ZIYAD KHALED ALSAIF      ID: 446102881
    NAME: YAMMAN MOHAMMED HABKARI  ID: 446103778
    NAME: FERAS WALEED ALDAIJ      ID: 446103583
*/

import java.util.Scanner;

// Member class
class Member {

    private int id;
    private String name;
    private int borrowedCount;

    private int numViewBorrowed;
    private int numBorrows;
    private int numReturns;
    private double sessionFees;

    // Global statistics
    public static double TotalRevenue = 0;
    public static int TotalViewBorrowed = 0;
    public static int TotalBorrows = 0;
    public static int TotalReturns = 0;

    public Member(int id, String name, int borrowedCount) {
        this.id = id;
        this.name = name;
        this.borrowedCount = borrowedCount;
    }

    private boolean canBorrow() {
        return borrowedCount < 5;
    }

    private boolean canReturn() {
        return borrowedCount > 0;
    }

    public void viewBorrowedCount() {
        System.out.println("You currently have " + borrowedCount + " book(s).");
        numViewBorrowed++;
        TotalViewBorrowed++;
    }

    public boolean borrowOne() {
        if (!canBorrow()) {
            System.out.println("Error: You cannot borrow more than 5 books!");
            return false;
        }

        borrowedCount++;
        numBorrows++;
        sessionFees += 0.50;

        TotalBorrows++;
        TotalRevenue += 0.50;

        System.out.println("Book borrowed successfully! (Fee: 0.50)");
        return true;
    }

    public boolean returnOne() {
        if (!canReturn()) {
            System.out.println("Error: You have no books to return!");
            return false;
        }

        borrowedCount--;
        numReturns++;
        TotalReturns++;

        System.out.println("Book returned successfully!");
        return true;
    }

    public void displayStatistics() {
        System.out.println("\n--- Session Summary ---");
        System.out.println("Times viewed borrowed count: " + numViewBorrowed);
        System.out.println("Books borrowed this session: " + numBorrows);
        System.out.println("Books returned this session: " + numReturns);
        System.out.println("Session fees: " + sessionFees);
    }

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



// Main simulator class
public class LibrarySimulator {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Member m1 = new Member(446102881, "ZIYAD", 0);
        Member m2 = new Member(446103778, "YAMMAN", 0);
        Member m3 = new Member(446103583, "FERAS", 0);

        boolean running = true;

        while (running) {
            System.out.println("\n===== Welcome to the Library System =====");
            System.out.println("1. User: " + m1.getName());
            System.out.println("2. User: " + m2.getName());
            System.out.println("3. User: " + m3.getName());
            System.out.println("4. Login as Administrator");
            System.out.println("5. Exit");
            System.out.print("Select an option: ");

            int choice = input.nextInt();

            if (choice == 5) {
                System.out.println("Exiting... Goodbye!");
                running = false;
            }

            else if (choice >= 1 && choice <= 3) {

                Member current;
                if (choice == 1) current = m1;
                else if (choice == 2) current = m2;
                else current = m3;

                boolean active = true;

                while (active) {
                    System.out.println("\n===== User Menu (" + current.getName() + ") =====");
                    System.out.println("1. View Borrowed Books Count");
                    System.out.println("2. Borrow Book");
                    System.out.println("3. Return Book");
                    System.out.println("4. View Session Summary");
                    System.out.println("5. Exit to Main Menu");
                    System.out.print("Select an option: ");

                    int c = input.nextInt();

                    switch (c) {

                        case 1:
                            current.viewBorrowedCount();
                            break;

                        case 2:
                            current.borrowOne();
                            break;

                        case 3:
                            current.returnOne();
                            break;

                        case 4:
                            current.displayStatistics();
                            break;

                        case 5:
                            current.reset();
                            active = false;
                            break;

                        default:
                            System.out.println("Invalid choice!");
                    }
                }
            }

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

                        case 2:
                            if (Member.TotalBorrows > Member.TotalReturns)
                                System.out.println("Most Frequent: Borrow");
                            else if (Member.TotalReturns > Member.TotalBorrows)
                                System.out.println("Most Frequent: Return");
                            else
                                System.out.println("Both operations are equal.");
                            break;

                        case 3:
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