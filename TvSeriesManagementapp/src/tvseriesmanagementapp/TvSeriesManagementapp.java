
package tvseriesmanagementapp;

import java.util.Scanner;
//The main application class
public class TvSeriesManagementapp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);//scanner object to take user input
        Series seriesApp = new Series();// instance  of series class to handle functionality
//loop to keep showing the menu until the user chooses to exit
        while (true) {
            //Display main menu options
            System.out.println("\nLATEST SERIES - 2025");
            System.out.println("Please select one of the following menu items:");
            System.out.println("(1) Capture a new series.");
            System.out.println("(2) Search for a series.");
            System.out.println("(3) Update series age restriction.");
            System.out.println("(4) Delete a series.");
            System.out.println("(5) Print series report - 2025.");
            System.out.println("(6) Exit Application.");
            System.out.print("Enter choice: ");

            String choice = sc.nextLine(); //read user's menu choice
//handle user input using switchcase
            switch (choice) {
                case "1":
                    //option 1: add a new series
                    seriesApp.captureSeries();
                    break;
                case "2":
                    //option 2: search for an existing series
                    seriesApp.searchSeries();
                    break;
                    //Option 3: update the age restriction of a series
                case "3":
                    seriesApp.updateSeries();
                    break;
                    //option 4: delete a series
                case "4":
                    seriesApp.deleteSeries();
                    break;
                    //option 5: Print all series in a report format
                case "5":
                    seriesApp.seriesReport();
                    break;
                    //option 6: exit application
                case "6":
                    seriesApp.exitSeriesApplication();
                    break;
                default:
                    //Handles invalid inputs
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}
