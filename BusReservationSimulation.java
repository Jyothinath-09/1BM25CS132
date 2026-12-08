class BusReservation {
    private final int busNumber;
    private final int seatNumber;
    private boolean seatAvailable = true;
    private final boolean useSynchronization;

    public BusReservation(int busNumber, int seatNumber, boolean useSynchronization) {
        this.busNumber = busNumber;
        this.seatNumber = seatNumber;
        this.useSynchronization = useSynchronization;
    }

    public void bookSeat(String customerName) {
        if (useSynchronization) {
            bookSeatSynchronized(customerName);
        } else {
            bookSeatUnsynchronized(customerName);
        }
    }

    private void bookSeatUnsynchronized(String customerName) {
        System.out.println(customerName + " checking availability for Bus " + busNumber + ", Seat " + seatNumber + "...");
        if (seatAvailable) {
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            seatAvailable = false;
            System.out.println("SUCCESS (Unsync): Seat " + seatNumber + " booked by " + customerName);
        } else {
            System.out.println("FAILED (Unsync): Seat " + seatNumber + " already taken. (" + customerName + ")");
        }
    }

    private synchronized void bookSeatSynchronized(String customerName) {
        System.out.println(customerName + " checking availability for Bus " + busNumber + ", Seat " + seatNumber + "...");
        if (seatAvailable) {
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            seatAvailable = false;
            System.out.println("SUCCESS (Sync): Seat " + seatNumber + " booked by " + customerName);
        } else {
            System.out.println("FAILED (Sync): Seat " + seatNumber + " already taken. (" + customerName + ")");
        }
    }
}

class BookingTask implements Runnable {
    private final BusReservation reservation;
    private final String customerName;

    public BookingTask(BusReservation reservation, String customerName) {
        this.reservation = reservation;
        this.customerName = customerName;
    }

    @Override
    public void run() {
        reservation.bookSeat(customerName);
    }
}

public class BusReservationSimulation {
    private static void runSimulation(String title, boolean sync) throws InterruptedException {
        System.out.println("=== " + title + " ===");
        BusReservation seat12 = new BusReservation(101, 12, sync);

        Thread t1 = new Thread(new BookingTask(seat12, "Customer-1"));
        Thread t2 = new Thread(new BookingTask(seat12, "Customer-2"));
        Thread t3 = new Thread(new BookingTask(seat12, "Customer-3"));

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();
        System.out.println();
    }

    public static void main(String[] args) throws InterruptedException {
        runSimulation("Without Synchronization (Race Condition)", false);
        runSimulation("With Synchronization (Thread-Safe)", true);
    }
}
