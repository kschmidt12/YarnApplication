package entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

/**
 * Represents the response returned by the Tavily search API.
 * Contains the search query and a list of search results.
 * Unknown JSON properties are ignored during deserialization.
 *
 * @author Katie Schmidt
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class TavilyResponse {

    private String query;
    private List<TavilyResult> results;

    /**
     * Instantiates a new Tavily response.
     */
    public TavilyResponse() {
    }

    /**
     * Gets the search query.
     *
     * @return the search query
     */
    public String getQuery() {
        return query;
    }

    /**
     * Sets the search query.
     *
     * @param query the search query
     */
    public void setQuery(String query) {
        this.query = query;
    }

    /**
     * Gets the list of search results.
     *
     * @return the search results
     */
    public List<TavilyResult> getResults() {
        return results;
    }

    /**
     * Sets the list of search results.
     *
     * @param results the search results
     */
    public void setResults(List<TavilyResult> results) {
        this.results = results;
    }
}
