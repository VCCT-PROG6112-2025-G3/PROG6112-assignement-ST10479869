
package flightbookingsystem;

//The Parent class
public class Booking {
         private int bookingId;       // Unique ID for each booking
    private String customerName; // Name of the customer
    private String destination;  // Flight destination

    // Constructor to initialize booking details
    public Booking(int bookingId, String customerName, String destination) {
        this.bookingId = bookingId;
        this.customerName = customerName;
        this.destination = destination;
    }

    // Getters
    public int getBookingId() { return bookingId; }
    public String getCustomerName() { return customerName; }
    public String getDestination() { return destination; }

    // Method to return booking details as a formatted string
    public String getDetails() {
        return "BookingID: " + bookingId +
               " | Customer: " + customerName +
               " | Destination: " + destination;
    }
}
// the end----------------------------------------------------------------


