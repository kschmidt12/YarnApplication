package persistence;

import com.fasterxml.jackson.databind.ObjectMapper;
import entity.TavilyResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.ws.rs.client.*;
import javax.ws.rs.core.MediaType;

import java.util.Map;

/**
 * Communicates with the Tavily API to retrieve free crochet
 * patterns based on the user's selected yarn weight.
 *
 * @author Katie Schmidt
 */
public class TavilyDao {

    private final Logger logger = LogManager.getLogger(this.getClass());

    /**
     * Searches for free crochet patterns using the specified yarn weight.
     *
     * @param yarnWeight the weight of the selected yarn
     * @return the Tavily search response containing pattern results
     * @throws Exception if the API request or response processing fails
     */
    public TavilyResponse searchProjects(String yarnWeight) throws Exception {

        String apiKey = System.getenv("TAVILY_API_KEY");

        if (apiKey == null || apiKey.isBlank()) {
            apiKey = System.getProperty("TAVILY_API_KEY");
        }

        if (apiKey == null || apiKey.isBlank()) {
            logger.error("Tavily API key is missing");
            throw new IllegalStateException("Tavily API key is missing");
        }

        String query = "free crochet patterns using weight " + yarnWeight + " yarn";

        Client client = ClientBuilder.newClient();

        try {
            WebTarget target = client.target("https://api.tavily.com/search");
            ObjectMapper mapper = new ObjectMapper();

            String json = mapper.writeValueAsString(
                    Map.of("query", query, "max_results", 5)
            );
            logger.debug("Searching Tavily for yarn weight {}", yarnWeight);

            String response = target.request(MediaType.APPLICATION_JSON)
                    .header("Authorization", "Bearer " + apiKey)
                    .post(Entity.json(json), String.class);

            TavilyResponse tavilyResponse =
                    mapper.readValue(response, TavilyResponse.class);

            logger.debug("Tavily search completed successfully");

            return tavilyResponse;

        } finally {
            client.close();
        }
    }
}