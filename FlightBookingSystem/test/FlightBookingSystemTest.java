import flightbookingsystem.AirlineBooking;
import flightbookingsystem.Booking;
import flightbookingsystem.FlightBookingSystemTestHelper;
import org.junit.Test;
import static org.junit.Assert.*;
import org.junit.Before;


public class FlightBookingSystemTest {

    private Booking booking1;
    private AirlineBooking booking2;

    @Before
    public void setUp() {
        booking1 = new Booking(101, "Alice", "London");
        booking2 = new AirlineBooking(202, "Bob", "Paris", "Qatar Airways", 750.0);
    }

    // Booking class tests
    @Test
    public void testBookingDetails() {
        assertEquals("BookingID: 101 | Customer: Alice | Destination: London",
                booking1.getDetails());
    }

    @Test
    public void testBookingGetters() {
        assertEquals(101, booking1.getBookingId());
        assertEquals("Alice", booking1.getCustomerName());
        assertEquals("London", booking1.getDestination());
    }

    // AirlineBooking class tests
    @Test
    public void testAirlineBookingDetails() {
        String expected = "BookingID: 202 | Customer: Bob | Destination: Paris | Airline: Qatar Airways | Ticket Price: R750.0";
        assertEquals(expected, booking2.getDetails());
    }

    @Test
    public void testAirlineBookingGetters() {
        assertEquals(202, booking2.getBookingId());
        assertEquals("Bob", booking2.getCustomerName());
        assertEquals("Paris", booking2.getDestination());
    }

    // FlightBookingSystem logic tests
    @Test
    public void testAddAndSearchBooking() {
        // Reset state for testing
        FlightBookingSystemTestHelper.resetSystem();

        AirlineBooking ab = new AirlineBooking(303, "Charlie", "Tokyo", "Emirates", 800.0);
        FlightBookingSystemTestHelper.addBooking(ab);

        Booking found = FlightBookingSystemTestHelper.searchBookingById(303);
        assertNotNull(found);
        assertEquals("Charlie", found.getCustomerName());
    }

    @Test
    public void testCancelBooking() {
        // Reset state
        FlightBookingSystemTestHelper.resetSystem();

        AirlineBooking ab = new AirlineBooking(404, "David", "Rome", "Turkish Airlines", 650.0);
        FlightBookingSystemTestHelper.addBooking(ab);

        assertNotNull(FlightBookingSystemTestHelper.searchBookingById(404));

        // Cancel booking
        boolean cancelled = FlightBookingSystemTestHelper.cancelBookingById(404);
        assertTrue(cancelled);

        // Ensure it's gone
        assertNull(FlightBookingSystemTestHelper.searchBookingById(404));
    }
}
// the end---------------------------------------------------------------