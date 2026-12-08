import java.util.InputMismatchException;
import java.util.Scanner;

class SeatAlreadyBookedException extends Exception {
    public SeatAlreadyBookedException(String message) {
        super(message);
    }
}

class Reservation {
    private static final int TOTAL_SEATS = 10;
    private final boolean[] seats = new boolean[TOTAL_SEATS + 1]; // 1-indexed seats 1..10

    public void reserveSeat(int seatNumber, String passengerName) throws SeatAlreadyBookedException {
        if (seatNumber < 1 || seatNumber > TOTAL_SEATS) {
            throw new IllegalArgumentException("Invalid seat number: " + seatNumber + ". Must be between 1 and " + TOTAL_SEATS + ".");
        }
        if (seats[seatNumber]) {
            throw new SeatAlreadyBookedException("Seat " + seatNumber + " is already booked!");
        }
        seats[seatNumber] = true;
        System.out.println("Reservation confirmed! Seat " + seatNumber + " booked for " + passengerName + ".");
    }
}

public class RailwayReservationSystem {
    public static void main(String[] args) {
        Reservation reservation = new Reservation();
        Scanner scanner = new Scanner(System.in);

        String choice;
        do {
            try {
                System.out.print("\nEnter passenger name: ");
                String name = scanner.nextLine().trim();

                System.out.print("Enter seat number to reserve (1-10): ");
                int seatNo = scanner.nextInt();
                scanner.nextLine(); // consume newline

                reservation.reserveSeat(seatNo, name);
            } catch (InputMismatchException e) {
                System.out.println("Error: Incorrect user input! Please enter a valid integer for seat number.");
                scanner.nextLine(); // clear invalid token
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (SeatAlreadyBookedException e) {
                System.out.println("Booking Failed: " + e.getMessage());
            } finally {
                System.out.println("Transaction status: Reservation attempt completed.");
            }

            System.out.print("Do you want to make another reservation? (yes/no): ");
            choice = scanner.nextLine().trim();
        } while (choice.equalsIgnoreCase("yes"));

        scanner.close();
        System.out.println("Thank you for using Railway Reservation Management System.");
    }
}
