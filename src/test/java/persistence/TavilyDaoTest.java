package persistence;

import entity.TavilyResponse;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the TavilyDao integration with the external Tavily API.
 * Verifies that crochet pattern search results are returned
 * for a specified yarn weight.
 *
 * @author Katie Schmidt
 */
class TavilyDaoTest {

    /**
     * Verifies that searching for crochet patterns using
     * a specified yarn weight returns a non-null results collection.
     *
     * @throws Exception if the API request or response processing fails
     */
    @Test
    void searchProjects() throws Exception {

        TavilyDao tavilyDao = new TavilyDao();

        TavilyResponse response = tavilyDao.searchProjects("4");

        assertNotNull(response.getResults());
        assertNotNull(response);
        assertNotNull(response.getResults());
        assertFalse(response.getResults().isEmpty());
    }
}