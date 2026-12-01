package entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Represents an individual search result returned by the Tavily API.
 * Contains the title, URL, and content of a crochet pattern result.
 * Unknown JSON properties are ignored during deserialization.
 *
 * @author Katie Schmidt
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class TavilyResult {

    private String title;
    private String url;
    private String content;

    /**
     * Instantiates a new Tavily result.
     */
    public TavilyResult() {
    }

    /**
     * Gets the title of the search result.
     *
     * @return the result title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the title of the search result.
     *
     * @param title the result title
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Gets the URL of the search result.
     *
     * @return the result URL
     */
    public String getUrl() {
        return url;
    }

    /**
     * Sets the URL of the search result.
     *
     * @param url the result URL
     */
    public void setUrl(String url) {
        this.url = url;
    }

    /**
     * Gets the content of the search result.
     *
     * @return the result content
     */
    public String getContent() {
        return content;
    }

    /**
     * Sets the content of the search result.
     *
     * @param content the result content
     */
    public void setContent(String content) {
        this.content = content;
    }
}
