
package tvseriesmanagementapp;

public class SeriesModel {
    public String seriesId;
    public String seriesName;
    public int seriesAge;
    public int seriesNumberOfEpisodes;
// This is a constructor ,it inirializes a new series object with the given values
    public SeriesModel(String seriesId, String seriesName, int seriesAge, int seriesNumberOfEpisodes) {
        this.seriesId = seriesId;
        this.seriesName = seriesName;
        this.seriesAge = seriesAge;
        this.seriesNumberOfEpisodes = seriesNumberOfEpisodes;
    }
//Overiding toSting method to display the series details in a readable format
    @Override
    public String toString() {
        return "SERIES ID: " + seriesId +
               "\nSERIES NAME: " + seriesName +
               "\nSERIES AGE RESTRICTION: " + seriesAge +
               "\nNUMBER OF EPISODES: " + seriesNumberOfEpisodes;
    }
}
