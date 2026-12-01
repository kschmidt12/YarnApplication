package controller;

import util.PropertiesLoader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Properties;

/**
 * Begins the authentication process using AWS Cognito.
 * Loads the required configuration properties and redirects
 * the user to the Cognito-hosted login page.
 */
@WebServlet(urlPatterns = {"/logIn"})
public class LogIn extends HttpServlet implements PropertiesLoader {

    Properties properties;
    private final Logger logger = LogManager.getLogger(this.getClass());

    public static String CLIENT_ID;
    public static String LOGIN_URL;
    public static String REDIRECT_URL;

    /**
     * Initializes the servlet and loads the Cognito configuration.
     *
     * @throws ServletException if servlet initialization fails
     */
    @Override
    public void init() throws ServletException {
        super.init();
        loadProperties();
    }

    /**
     * Loads the Cognito client ID, login URL, and redirect URL
     * from the configuration properties file.
     *
     * @throws ServletException if required properties cannot be loaded
     */
    private void loadProperties() throws ServletException {
        try {
            properties = loadProperties("/cognito.properties");

            CLIENT_ID = properties.getProperty("client.id");
            LOGIN_URL = properties.getProperty("loginURL");
            REDIRECT_URL = properties.getProperty("redirectURL");

            if (CLIENT_ID == null || CLIENT_ID.isBlank()
                    || LOGIN_URL == null || LOGIN_URL.isBlank()
                    || REDIRECT_URL == null || REDIRECT_URL.isBlank()) {

                throw new IllegalStateException(
                        "Required Cognito properties are missing");
            }

            logger.debug("Cognito login properties loaded successfully");

        } catch (Exception e) {
            logger.error("Unable to load Cognito login properties", e);

            throw new ServletException(
                    "Unable to initialize Cognito authentication", e);
        }
    }

    /**
     * Redirects the user to the AWS Cognito-hosted login page
     * to begin the authentication process.
     *
     * @param req the HTTP request
     * @param resp the HTTP response
     * @throws ServletException if a servlet error occurs
     * @throws IOException if an input or output error occurs
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String url = LOGIN_URL
                + "?response_type=code&client_id=" + CLIENT_ID
                + "&redirect_uri=" + REDIRECT_URL;

        logger.debug("Redirecting user to Cognito login page");

        resp.sendRedirect(url);
    }
}