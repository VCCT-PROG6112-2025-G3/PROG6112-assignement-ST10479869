
package flightbookingsystem;

//This is program about FlightBookingSystem which have 4 Classes ,one for booking class as the parent class
//And AirlineBooking as the child class and flightbooking system as the main class
//the last class is the flightbookingsystemTestHelper class which contain helper methods for unit tests
import java.util.Scanner;

public class FlightBookingSystem {
    private static Booking[] bookings = new Booking[20]; // Array to store up to 20 bookings
    private static int count = 0; // Keeps track of how many bookings are stored

    // array of airlines 
    private static String[] airlines = {
        "Emirates", "Qatar Airways", "British Airways",
        "Singapore Airlines", "Turkish Airlines", "Air France",
        "FlySafair", "Lufthansa", "Ethiopian Airlines"
    };
//array of tickect prices
    private static double[] prices = {
        8000.0, 7500.0, 7000.0,
        7200.0, 6500.0, 6800.0,
        6700.0, 7100.0, 6000.0
    };

    // Main method 
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;
        // Menu loop
        do {
            System.out.println("\n=== Flight Booking System ===");
            System.out.println("1. Add Airline Booking");
            System.out.println("2. View All Bookings");
            System.out.println("3. Search Booking by ID");
            System.out.println("4. Cancel Booking");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); 
            // Handle user choice
            switch (choice) {
                case 1:
                    addAirlineBooking(scanner);
                    break;
                case 2:
                    viewAllBookings();
                    break;
                case 3:
                    searchBooking(scanner);
                    break;
                case 4:
                    cancelBooking(scanner);
                    break;
                case 0:
                    System.out.println("Thank you for using Flight Booking System!");
                    break;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        } while (choice != 0);
    }

    // Add new booking
    private static void addAirlineBooking(Scanner scanner) {
        if (count >= bookings.length) { // this Checks if array is full
            System.out.println("Booking list full!");
            return;
        }

        // Getting booking details from user
        System.out.print("Enter Booking ID: ");
        int id = scanner.nextInt(); scanner.nextLine();
        System.out.print("Enter Customer Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Destination: ");
        String dest = scanner.nextLine();

        // This Shows airline options
        System.out.println("Select Airline:");
        for (int i = 0; i < airlines.length; i++) {
            System.out.println((i+1) + ". " + airlines[i] + " (R" + prices[i] + ")");
        }
        System.out.print("Enter choice (1-" + airlines.length + "): ");
        int airlineChoice = scanner.nextInt();
        scanner.nextLine();

        // Validate airline choice
        String airline;
        double price;
        if (airlineChoice >= 1 && airlineChoice <= airlines.length) {
            airline = airlines[airlineChoice - 1];
            price = prices[airlineChoice - 1];
        } else {
            System.out.println("Invalid choice. Defaulting to 'Unknown Airline' with price R0.");
            airline = "Unknown Airline";
            price = 0.0;
        }

        // Create booking and store in array
        bookings[count++] = new AirlineBooking(id, name, dest, airline, price);
        System.out.println("Airline booking added successfully!");
    }

    // View all bookings
    private static void viewAllBookings() {
        System.out.println("\n=== All Flight Bookings ===");
        if (count == 0) {
            System.out.println("No bookings yet.");
        }
        for (int i = 0; i < count; i++) {
            System.out.println(bookings[i].getDetails());
        }
    }

    // Search booking by ID
    private static void searchBooking(Scanner scanner) {
        System.out.print("Enter booking ID to search: ");
        int id = scanner.nextInt();
        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (bookings[i].getBookingId() == id) {
                System.out.println("Found: " + bookings[i].getDetails());
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Booking not found!");
        }
    }
    // Cancel booking by ID
    private static void cancelBooking(Scanner scanner) {
        System.out.print("Enter booking ID to cancel: ");
        int id = scanner.nextInt();
        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (bookings[i].getBookingId() == id) {
                // Shift all bookings left to fill the gap
                for (int j = i; j < count - 1; j++) {
                    bookings[j] = bookings[j + 1];
                }
                bookings[count - 1] = null;
                count--;
                System.out.println("Booking cancelled successfully!");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Booking not found!");
        }
    }
}
// the end-------------------------------------------------------------------------------------S
