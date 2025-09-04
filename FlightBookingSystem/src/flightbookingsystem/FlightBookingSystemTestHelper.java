package flightbookingsystem;
//The helper class which have methods for unit tests
public class FlightBookingSystemTestHelper {
    private static Booking[] bookings = new Booking[20];
    private static int count = 0;

    // Reset system before each test
    public static void resetSystem() {
        bookings = new Booking[20];
        count = 0;
    }

    // Add booking
    public static void addBooking(Booking b) {
        if (count < bookings.length) {
            bookings[count++] = b;
        }
    }

    // Search by ID
    public static Booking searchBookingById(int id) {
        for (int i = 0; i < count; i++) {
            if (bookings[i].getBookingId() == id) {
                return bookings[i];
            }
        }
        return null;
    }

    // Cancel booking by ID
    public static boolean cancelBookingById(int id) {
        for (int i = 0; i < count; i++) {
            if (bookings[i].getBookingId() == id) {
                for (int j = i; j < count - 1; j++) {
                    bookings[j] = bookings[j + 1];
                }
                bookings[count - 1] = null;
                count--;
                return true;
            }
        }
        return false;
    }
}
// the end----------------------------------------------------------------------------------------