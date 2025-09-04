package tvseriesmanagementapp;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
//This is the class for UNIT TESTS
public class SeriesTest {
    private Series seriesApp;

    @Before
    public void setUp() {
        seriesApp = new Series();
        // preload one series for testing
        seriesApp.addSeries(new SeriesModel("101", "Extreme Sports", 12, 10));
    }

    // 1. Test searching for a series that exists
    @Test
    public void TestSearchSeries_Found() {
        SeriesModel result = seriesApp.findSeriesById("101");
        assertNotNull("Series should be found", result);
        assertEquals("Extreme Sports", result.seriesName);
        assertEquals(12, result.seriesAge);
        assertEquals(10, result.seriesNumberOfEpisodes);
    }

    // 2. Test searching for a series that does NOT exist
    @Test
    public void TestSearchSeries_NotFound() {
        SeriesModel result = seriesApp.findSeriesById("999");
        assertNull("Series should not be found", result);
    }

    // 3. Test updating a series
    @Test
    public void TestUpdateSeries() {
        boolean updated = seriesApp.updateSeries("101", "Extreme Sports 2025", 15, 12);
        assertTrue("Series should be updated", updated);

        SeriesModel result = seriesApp.findSeriesById("101");
        assertEquals("Extreme Sports 2025", result.seriesName);
        assertEquals(15, result.seriesAge);
        assertEquals(12, result.seriesNumberOfEpisodes);
    }

    // 4. Test deleting a series
    @Test
    public void TestDeleteSeries() {
        boolean deleted = seriesApp.deleteSeries("101");
        assertTrue("Series should be deleted", deleted);

        SeriesModel result = seriesApp.findSeriesById("101");
        assertNull("Series should no longer exist", result);
    }

    // 5. Test deleting a non-existent series
    @Test
    public void TestDeleteSeries_NotFound() {
        boolean deleted = seriesApp.deleteSeries("999");
        assertFalse("Series should not be deleted", deleted);
    }

    // 6. Test valid age restriction
    @Test
    public void TestSeriesAgeRestriction_Valid() {
        assertTrue(seriesApp.isValidAge(2));
        assertTrue(seriesApp.isValidAge(10));
        assertTrue(seriesApp.isValidAge(18));
    }

    // 7. Test invalid age restriction
    @Test
    public void TestSeriesAgeRestriction_Invalid() {
        assertFalse(seriesApp.isValidAge(1));
        assertFalse(seriesApp.isValidAge(0));
        assertFalse(seriesApp.isValidAge(19));
        assertFalse(seriesApp.isValidAge(50));
    }
}
