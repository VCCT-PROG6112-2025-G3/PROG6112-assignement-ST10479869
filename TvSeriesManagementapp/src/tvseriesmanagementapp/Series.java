
package tvseriesmanagementapp;

import java.util.ArrayList;
import java.util.Scanner;

public class Series {
    //list to store all series objects
    private ArrayList<SeriesModel> seriesList = new ArrayList<>();
    //scanner object for user input
    private Scanner scanner = new Scanner(System.in);

   

    //method to capture a new series from the user
    public void captureSeries() {
        System.out.print("Enter the series id: ");
        String id = scanner.nextLine();

        System.out.print("Enter the series name: ");
        String name = scanner.nextLine();
// input validation for age restriction
        int age;
        while (true) {
            try {
                System.out.print("Enter the series age restriction: ");
                age = Integer.parseInt(scanner.nextLine());
                //check if age is valid between 2 and 18
                if (age >= 2 && age <= 18) {
                    break;//valid input ,exit loop
                } else {
                    System.out.println("You have entered an incorrect series age!!! Please re-enter (2-18).");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number between 2 and 18.");
            }
        }

        System.out.print("Enter the number of episodes: ");
        int episodes = Integer.parseInt(scanner.nextLine());// read number of episodes
// add the new series to the list
        seriesList.add(new SeriesModel(id, name, age, episodes));
        System.out.println("Series processed successfully!!!");
    }

    //method to search for  a series by ID
    public void searchSeries() {
        System.out.print("Enter the series id to search: ");
        String id = scanner.nextLine();
        
        SeriesModel found = findSeriesById(id);
        if (found != null) {
            System.out.println(found);
        } else {
            System.out.println("Series with Series ID: " + id + " was not found!");
        }
    }

   //Method to update an existing series
    public void updateSeries() {
        System.out.print("Enter the series id to update: ");
        String id = scanner.nextLine();
        SeriesModel s = findSeriesById(id);
        if (s != null) {
            //allow user to update details ,if the series is found
            System.out.print("Enter the series name: ");
            s.seriesName = scanner.nextLine();

            System.out.print("Enter the age restriction: ");
            s.seriesAge = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter the number of episodes: ");
            s.seriesNumberOfEpisodes = Integer.parseInt(scanner.nextLine());

            System.out.println("Series updated successfully!");
        } else {
            //if not found the user will be notified that the series is not found
            System.out.println("Series with Series ID: " + id + " was not found!");
        }
    }

   //mrthod to delete a series
    public void deleteSeries() {
        System.out.print("Enter the series id to delete: ");
        String id = scanner.nextLine();
        SeriesModel s = findSeriesById(id);
        if (s != null) {
            //Asks users to confirm deletion before removing
            System.out.print("Are you sure you want to delete series " + id + "? (Y/N): ");
            String confirm = scanner.nextLine();
            if (confirm.equalsIgnoreCase("Y")) {
                seriesList.remove(s);
                System.out.println("Series with Series ID: " + id + " WAS deleted!");
            }
        } else {
            System.out.println("Series with Series ID: " + id + " was not found!");
        }
    }

    //Methof to print all series in a report
    public void seriesReport() {
        System.out.println("*************** SERIES REPORT ***************");
        int count = 1;
        for (SeriesModel s : seriesList) {
            System.out.println("Series " + count++);
            System.out.println(s);//calls toString() from seriesmodel class
            System.out.println("--------------------------------------------");
        }
    }

    //method to exit application
    public void exitSeriesApplication() {
        System.out.println("Exiting application... Goodbye!");
        System.exit(0);
    }

    //  HELPER METHODS FOR  UNIT TESTING
//add series(used for unit test)
    public void addSeries(SeriesModel s) {
        seriesList.add(s);
    }
//find a series by ID
    public SeriesModel findSeriesById(String id) {
        for (SeriesModel s : seriesList) {
            if (s.seriesId.equals(id)) {
                return s;
            }
        }
        return null;
    }

   //Update series by ID(used in unit tests)
public boolean updateSeries(String id, String newName, int newAge, int newEpisodes) {
    for (SeriesModel s : seriesList) {
        if (s.seriesId.equals(id)) {
            s.seriesName = newName;
            s.seriesAge = newAge;
            s.seriesNumberOfEpisodes = newEpisodes;
            return true; 
        }
    }
    return false; 
}

  //delete series by ID(used in unit tests)Ssssss
public boolean deleteSeries(String id) {
    for (SeriesModel s : seriesList) {
        if (s.seriesId.equals(id)) {
            seriesList.remove(s);
            return true; 
        }
    }
    return false; 
}

    public boolean isValidAge(int age) {
        return (age >= 2 && age <= 18);
    }
}
//the end
