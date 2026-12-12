/*
Java 7/11/2026

Develop a Java program to create a class Reservation in Railway Reservation 
Management System with methods to reserve seats. The application should:
- Handle invalid seat numbers.
- Handle incorrect user input.
- Throw a custom exception SeatAlreadyBookedException.
- Use multiple catch clauses.
- Use finally to display transaction completion status.
*/

import java.util.InputMismatchException;
import java.util.Scanner;

// Custom Exception for already booked seat
class SeatAlreadyBookedException extends Exception {
    public SeatAlreadyBookedException(String message) {
        super(message);
    }
}

class Reservation {
    static final int TOTAL_SEATS = 5;
    boolean[] seats = new boolean[TOTAL_SEATS + 1]; // 1-indexed seats

    public void reserveSeat(int seatNumber) throws SeatAlreadyBookedException, IllegalArgumentException {
        if (seatNumber < 1 || seatNumber > TOTAL_SEATS) {
            throw new IllegalArgumentException("Invalid seat number " + seatNumber);
        }

        if (seats[seatNumber]) {
            throw new SeatAlreadyBookedException("Seat " + seatNumber + " is booked!");
        }

        seats[seatNumber] = true;
        System.out.println("Seat " + seatNumber + " booked successfully!");
    }

    public void displaySeatStatus() {
        System.out.print("Current Seat Status [1: Booked, O: Available]:\n");
        for (int i = 1; i <= TOTAL_SEATS; i++) {
            System.out.print("Seat " + i + ": " + (seats[i] ? "[1] " : "[O] "));
            System.out.println();
        }
    }
}

class lab5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Reservation r = new Reservation();

        System.out.println("=== Railway Reservation System ===");
        r.displaySeatStatus();

        String choice = "y";
        while (choice.equalsIgnoreCase("y")) {
            System.out.println("\n------------------------------------------------");
            try {
                System.out.print("Enter seat number to reserve (1 - 10): ");
                int seatNo = sc.nextInt(); 
                r.reserveSeat(seatNo);

            } catch (InputMismatchException ime) {
                System.out.println("Error: Incorrect input! Seat number must be a valid integer.");
                sc.nextLine(); 
            } catch (SeatAlreadyBookedException sabe) {
                System.out.println("Booking Error: Already booked ");
            } catch (IllegalArgumentException iae) {
                System.out.println("Validation Error: " + iae.getMessage());
            } catch (Exception e) {
                // Catch-all for any other unanticipated exception
                System.out.println("General Error: " + e.getMessage());
            } finally {
                // Finally block to always display transaction completion status
                System.out.println("Seat reservation transaction attempt completed.");
            }

            System.out.print("\nDo you want to book another seat? (y/n): ");
            choice = sc.next();
        }

        System.out.println("\nFinal Booking Chart:");
        railway.displaySeatStatus();
        System.out.println("Thank you for using Railway Reservation System!");
        sc.close();
    }
}