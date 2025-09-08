import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.List;

public class SeriesTest {

    SeriesModel testSeries1;
    SeriesModel testSeries2;

    @Before
    public void setUp() {
        // Clear the list and add two test series
        Series.clearSeriesList();
        testSeries1 = new SeriesModel("S001", "Stranger Things", 16, 25);
        testSeries2 = new SeriesModel("S002", "Breaking Bad", 18, 62);
        Series.addSeriesForTest(testSeries1);
        Series.addSeriesForTest(testSeries2);
    }

    @After
    public void tearDown() {
        Series.clearSeriesList();
    }

    @Test
    public void testSeriesModelProperties() {
        SeriesModel s = new SeriesModel("S003", "Dark", 18, 26);
        assertEquals("S003", s.getSeriesId());
        assertEquals("Dark", s.getSeriesName());
        assertEquals(18, s.getSeriesAge());
        assertEquals(26, s.getNumberOfEpisodes());

        s.setSeriesName("Dark Updated");
        s.setSeriesAge(17);
        s.setNumberOfEpisodes(30);

        assertEquals("Dark Updated", s.getSeriesName());
        assertEquals(17, s.getSeriesAge());
        assertEquals(30, s.getNumberOfEpisodes());
    }

    @Test
    public void testAddSeries() {
        int sizeBefore = Series.getSeriesList().size();
        SeriesModel newSeries = new SeriesModel("S003", "The Witcher", 17, 24);
        Series.addSeriesForTest(newSeries);
        int sizeAfter = Series.getSeriesList().size();
        assertEquals(sizeBefore + 1, sizeAfter);
    }

    @Test
    public void testDuplicateSeriesId() {
        SeriesModel duplicate = new SeriesModel("S001", "Another Show", 15, 10);
        boolean isDuplicate = Series.getSeriesList().stream()
                .anyMatch(s -> s.getSeriesId().equalsIgnoreCase(duplicate.getSeriesId()));
        assertTrue(isDuplicate);
    }

    @Test
    public void testSearchSeriesById() {
        String searchId = "S002";
        SeriesModel result = Series.getSeriesList().stream()
                .filter(s -> s.getSeriesId().equalsIgnoreCase(searchId))
                .findFirst()
                .orElse(null);
        assertNotNull(result);
        assertEquals("Breaking Bad", result.getSeriesName());
    }

    @Test
    public void testDeleteSeries() {
        String deleteId = "S002";
        SeriesModel toDelete = Series.getSeriesList().stream()
                .filter(s -> s.getSeriesId().equalsIgnoreCase(deleteId))
                .findFirst()
                .orElse(null);
        assertNotNull(toDelete);
        Series.getSeriesList().remove(toDelete);
        boolean stillExists = Series.getSeriesList().stream()
                .anyMatch(s -> s.getSeriesId().equalsIgnoreCase(deleteId));
        assertFalse(stillExists);
    }

    @Test
    public void testSaveAndLoadSeriesToFile() {
        Series.saveSeriesToFile();
        Series.clearSeriesList();
        assertEquals(0, Series.getSeriesList().size());

        Series.loadSeriesFromFile();
        List<SeriesModel> listAfterLoad = Series.getSeriesList();
        assertEquals(2, listAfterLoad.size());

        assertEquals("S001", listAfterLoad.get(0).getSeriesId());
        assertEquals("S002", listAfterLoad.get(1).getSeriesId());
    }
}
