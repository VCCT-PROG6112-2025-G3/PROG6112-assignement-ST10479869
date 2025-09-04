
package flightbookingsystem;

//the child class(subclass)
public class AirlineBooking extends Booking {
  private String airlineName;  // Selected airline name
    private double ticketPrice;  // Ticket price for the chosen airline

    // Constructor (calls parent constructor + adds airline info)
    public AirlineBooking(int bookingId, String customerName, String destination, String airlineName, double ticketPrice) {
        super(bookingId, customerName, destination); // Call parent constructor
        this.airlineName = airlineName;
        this.ticketPrice = ticketPrice;
    }

    // Override getDetails to include airline info and ticket price
    @Override
    public String getDetails() {
        return super.getDetails() + // Call parent method
               " | Airline: " + airlineName +
               " | Ticket Price: R" + ticketPrice;
    }
}
// the end----------------------------------------------------